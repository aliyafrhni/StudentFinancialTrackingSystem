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

@WebServlet("/AddAccountServlet")
public class AddAccountServlet extends HttpServlet {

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

        String accountName = request.getParameter("accountName");
        String accountType = request.getParameter("accountType");
        String balanceText = request.getParameter("balance");

        try {
            BigDecimal balance = new BigDecimal(balanceText);

            if (balance.compareTo(BigDecimal.ZERO) < 0) {
                response.sendRedirect("ManageAccountServlet?error=balance");
                return;
            }

            String sql = "INSERT INTO financial_accounts "
                    + "(user_id, account_name, account_type, balance) "
                    + "VALUES (?, ?, ?, ?)";

            try (Connection connection = DBConnection.getConnection()) {

                if (connection == null) {
                    response.sendError(
                            HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                            "Database connection failed.");
                    return;
                }

                try (PreparedStatement statement =
                        connection.prepareStatement(sql)) {

                    statement.setInt(1, userID);
                    statement.setString(2, accountName);
                    statement.setString(3, accountType);
                    statement.setBigDecimal(4, balance);

                    statement.executeUpdate();
                }
            }

            response.sendRedirect("ManageAccountServlet?success=added");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ManageAccountServlet?error=failed");
        }
    }
}
