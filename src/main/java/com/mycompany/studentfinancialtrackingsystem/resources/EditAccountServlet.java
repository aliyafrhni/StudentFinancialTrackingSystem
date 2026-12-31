/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.studentfinancialtrackingsystem.resources;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/EditAccountServlet")
public class EditAccountServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int userID = (Integer) session.getAttribute("userID");

        try {
            int accountID = Integer.parseInt(
                    request.getParameter("accountID"));

            String accountName = request.getParameter("accountName");
            String accountType = request.getParameter("accountType");

            BigDecimal balance = new BigDecimal(
                    request.getParameter("balance"));

            if (balance.compareTo(BigDecimal.ZERO) < 0) {
                response.sendRedirect("ManageAccountServlet?error=balance");
                return;
            }

            String sql = "UPDATE financial_accounts "
                    + "SET account_name = ?, account_type = ?, balance = ? "
                    + "WHERE account_id = ? AND user_id = ?";

            try (Connection connection = DBConnection.getConnection()) {

                if (connection == null) {
                    response.sendError(
                            HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                            "Database connection failed.");
                    return;
                }

                try (PreparedStatement statement =
                        connection.prepareStatement(sql)) {

                    statement.setString(1, accountName);
                    statement.setString(2, accountType);
                    statement.setBigDecimal(3, balance);
                    statement.setInt(4, accountID);
                    statement.setInt(5, userID);

                    statement.executeUpdate();
                }
            }

            response.sendRedirect("ManageAccountServlet?success=updated");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ManageAccountServlet?error=failed");
        }
    }
}