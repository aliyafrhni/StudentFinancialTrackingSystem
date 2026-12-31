/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.studentfinancialtrackingsystem.resources;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/AddExpenseServlet")
public class AddExpenseServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userID") == null) {
            response.sendRedirect("login.html");
            return;
        }

        int userID = (Integer) session.getAttribute("userID");

        String description = request.getParameter("description");
        String amountText = request.getParameter("amount");
        String category = request.getParameter("category");
        String expenseDate = request.getParameter("expenseDate");
        String accountIDText = request.getParameter("accountID");

        try {
            BigDecimal amount = new BigDecimal(amountText);
            int accountID = Integer.parseInt(accountIDText);

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                response.sendRedirect("ManageExpenseServlet?error=amount");
                return;
            }

            String checkSQL = "SELECT account_id FROM financial_accounts "
                    + "WHERE account_id = ? AND user_id = ?";

            String insertSQL = "INSERT INTO expenses "
                    + "(user_id, account_id, description, amount, category, expense_date) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            try (Connection conn = DBConnection.getConnection();
                    PreparedStatement checkPS = conn.prepareStatement(checkSQL)) {

                checkPS.setInt(1, accountID);
                checkPS.setInt(2, userID);

                try (ResultSet rs = checkPS.executeQuery()) {

                    if (!rs.next()) {
                        response.sendRedirect("ManageExpenseServlet?error=account");
                        return;
                    }
                }

                try (PreparedStatement insertPS = conn.prepareStatement(insertSQL)) {

                    insertPS.setInt(1, userID);
                    insertPS.setInt(2, accountID);
                    insertPS.setString(3, description);
                    insertPS.setBigDecimal(4, amount);
                    insertPS.setString(5, category);
                    insertPS.setDate(6, java.sql.Date.valueOf(expenseDate));

                    insertPS.executeUpdate();
                }
            }

            response.sendRedirect("ManageExpenseServlet?success=added");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ManageExpenseServlet?error=failed");
        }
    }
}
