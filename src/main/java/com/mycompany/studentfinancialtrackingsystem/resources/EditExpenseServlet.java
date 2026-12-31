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

@WebServlet("/EditExpenseServlet")
public class EditExpenseServlet extends HttpServlet {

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

        try {
            int expenseID = Integer.parseInt(
                    request.getParameter("expenseID"));

            int accountID = Integer.parseInt(
                    request.getParameter("accountID"));

            String description = request.getParameter("description");
            BigDecimal amount = new BigDecimal(
                    request.getParameter("amount"));
            String category = request.getParameter("category");
            String expenseDate = request.getParameter("expenseDate");

            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                response.sendRedirect("ManageExpenseServlet?error=amount");
                return;
            }

            try (Connection conn = DBConnection.getConnection()) {

                String sql = "UPDATE expenses SET account_id = ?, "
                        + "description = ?, amount = ?, category = ?, "
                        + "expense_date = ? "
                        + "WHERE expense_id = ? AND user_id = ? "
                        + "AND EXISTS (SELECT 1 FROM financial_accounts "
                        + "WHERE account_id = ? AND user_id = ?)";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setInt(1, accountID);
                    ps.setString(2, description);
                    ps.setBigDecimal(3, amount);
                    ps.setString(4, category);
                    ps.setDate(5, java.sql.Date.valueOf(expenseDate));
                    ps.setInt(6, expenseID);
                    ps.setInt(7, userID);
                    ps.setInt(8, accountID);
                    ps.setInt(9, userID);

                    ps.executeUpdate();
                }
            }

            response.sendRedirect("ManageExpenseServlet?success=updated");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ManageExpenseServlet?error=update");
        }
    }
}
