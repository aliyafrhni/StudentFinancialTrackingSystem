/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

package com.mycompany.studentfinancialtrackingsystem.resources;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/DeleteExpenseServlet")
public class DeleteExpenseServlet extends HttpServlet {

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

            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM expenses "
                       + "WHERE expense_id = ? AND user_id = ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, expenseID);
            ps.setInt(2, userID);

            ps.executeUpdate();

            ps.close();
            conn.close();

            response.sendRedirect("ManageExpenseServlet?success=deleted");

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("ManageExpenseServlet?error=delete");
        }
    }
}
