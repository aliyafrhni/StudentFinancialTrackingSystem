/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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

@WebServlet("/ManageExpenseServlet")
public class ManageExpenseServlet extends HttpServlet {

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

        ArrayList<Map<String, Object>> expenses = new ArrayList<>();
        ArrayList<Map<String, Object>> accounts = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {

            // Get student's expenses
            String expenseSQL = "SELECT expense_id, description, amount, "
                    + "category, expense_date FROM expenses "
                    + "WHERE user_id = ? ORDER BY expense_date DESC";

            try (PreparedStatement ps = conn.prepareStatement(expenseSQL)) {

                ps.setInt(1, userID);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        Map<String, Object> expense = new HashMap<>();

                        expense.put("expenseID", rs.getInt("expense_id"));
                        expense.put("description", rs.getString("description"));
                        expense.put("amount", rs.getBigDecimal("amount"));
                        expense.put("category", rs.getString("category"));
                        expense.put("expenseDate", rs.getDate("expense_date"));

                        expenses.add(expense);
                    }
                }
            }

            // Get student's financial accounts
            String accountSQL = "SELECT account_id, account_name "
                    + "FROM financial_accounts WHERE user_id = ?";

            try (PreparedStatement ps = conn.prepareStatement(accountSQL)) {

                ps.setInt(1, userID);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {
                        Map<String, Object> account = new HashMap<>();

                        account.put("accountID", rs.getInt("account_id"));
                        account.put("accountName", rs.getString("account_name"));

                        accounts.add(account);
                    }
                }
            }

            request.setAttribute("expenses", expenses);
            request.setAttribute("accounts", accounts);

            request.getRequestDispatcher("manage-expense.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load expenses.");
        }
    }
}
