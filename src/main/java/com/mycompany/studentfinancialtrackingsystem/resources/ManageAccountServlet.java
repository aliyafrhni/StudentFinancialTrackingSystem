/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.studentfinancialtrackingsystem.resources;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/ManageAccountServlet")
public class ManageAccountServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int userID = (Integer) session.getAttribute("userID");

        String userSQL = "SELECT name, email FROM users WHERE user_id = ?";
        String accountSQL = "SELECT account_id, account_name, "
                + "account_type, balance FROM financial_accounts "
                + "WHERE user_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Database connection failed.");
                return;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(userSQL)) {

                statement.setInt(1, userID);

                try (ResultSet result = statement.executeQuery()) {
                    if (result.next()) {
                        request.setAttribute("userName",
                                result.getString("name"));
                        request.setAttribute("userEmail",
                                result.getString("email"));
                    }
                }
            }

            ArrayList<Map<String, Object>> accounts = new ArrayList<>();

            try (PreparedStatement statement =
                    connection.prepareStatement(accountSQL)) {

                statement.setInt(1, userID);

                try (ResultSet result = statement.executeQuery()) {

                    while (result.next()) {

                        Map<String, Object> account = new HashMap<>();

                        account.put("accountID",
                                result.getInt("account_id"));

                        account.put("accountName",
                                result.getString("account_name"));

                        account.put("accountType",
                                result.getString("account_type"));

                        account.put("balance",
                                result.getBigDecimal("balance"));

                        accounts.add(account);
                    }
                }
            }

            request.setAttribute("accounts", accounts);

            request.getRequestDispatcher("manage-account.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load account information.");
        }
    }
}
