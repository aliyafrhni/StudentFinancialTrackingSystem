/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.studentfinancialtrackingsystem.resources;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Base64;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        String sql = "SELECT user_id, name, email, password, role "
                   + "FROM users WHERE email = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                response.sendRedirect("login.html?error=db");
                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setString(1, email);

                try (ResultSet result = statement.executeQuery()) {

                    if (result.next()) {

                        String storedPassword = result.getString("password");

                        if (verifyPassword(password, storedPassword)) {

                            HttpSession session = request.getSession();

                            session.setAttribute("userID",
                                    result.getInt("user_id"));

                            session.setAttribute("name",
                                    result.getString("name"));

                            session.setAttribute("email",
                                    result.getString("email"));

                            session.setAttribute("role",
                                    result.getString("role"));

                            response.sendRedirect("dashboard.jsp");

                        } else {
                            response.sendRedirect("login.html?error=invalid");
                        }

                    } else {
                        response.sendRedirect("login.html?error=invalid");
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("login.html?error=failed");
        }
    }

    private boolean verifyPassword(String password, String storedPassword)
            throws Exception {

        String[] parts = storedPassword.split(":");

        if (parts.length != 2) {
            return false;
        }

        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] storedHash = Base64.getDecoder().decode(parts[1]);

        KeySpec spec = new PBEKeySpec(
                password.toCharArray(), salt, 120000, 256
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] inputHash = factory.generateSecret(spec).getEncoded();

        return java.security.MessageDigest.isEqual(
                inputHash, storedHash
        );
    }
}