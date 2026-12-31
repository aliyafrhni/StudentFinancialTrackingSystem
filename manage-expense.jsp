<%-- 
    Document   : manage-expense
    Created on : 31 Dec 2026, 2:56:45 am
    Author     : User
--%>



<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Map"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("userID") == null) {
        response.sendRedirect("login.html");
        return;
    }

    ArrayList<Map<String, Object>> expenses =
        (ArrayList<Map<String, Object>>) request.getAttribute("expenses");

    ArrayList<Map<String, Object>> accounts =
        (ArrayList<Map<String, Object>>) request.getAttribute("accounts");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Expenses</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f6fc;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 1100px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 12px;
        }

        h2, h3 {
            color: #17365d;
        }

        .form-section {
            background: #f2f6fc;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 30px;
        }

        input, select {
            padding: 8px;
            margin: 5px 0;
            box-sizing: border-box;
        }

        button {
            padding: 9px 16px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            color: white;
        }

        .add-button {
            background: #17365d;
        }

        .update-button {
            background: #198754;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th, td {
            padding: 12px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #17365d;
            color: white;
        }

        .edit-form input, .edit-form select {
            width: 100%;
            margin-bottom: 5px;
        }

        a {
            color: #17365d;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Manage Expenses</h2>
    <p>View and manage your daily expenses.</p>

    <!-- ADD NEW EXPENSE -->
    <div class="form-section">

        <h3>Add New Expense</h3>

        <form action="AddExpenseServlet" method="POST">

            <label>Description:</label><br>
            <input type="text" name="description" required><br><br>

            <label>Amount (RM):</label><br>
            <input type="number" name="amount"
                   step="0.01" min="0.01" required><br><br>

            <label>Category:</label><br>
            <select name="category" required>
                <option value="">Select Category</option>
                <option value="Food">Food</option>
                <option value="Transport">Transport</option>
                <option value="Education">Education</option>
                <option value="Shopping">Shopping</option>
                <option value="Entertainment">Entertainment</option>
                <option value="Others">Others</option>
            </select><br><br>

            <label>Date:</label><br>
            <input type="date" name="expenseDate" required><br><br>

            <label>Financial Account:</label><br>
            <select name="accountID" required>
                <option value="">Select Account</option>

                <%
                    if (accounts != null) {
                        for (Map<String, Object> account : accounts) {
                %>
                    <option value="<%= account.get("accountID") %>">
                        <%= account.get("accountName") %>
                    </option>
                <%
                        }
                    }
                %>
            </select><br><br>

            <button type="submit" class="add-button">
                Add Expense
            </button>

        </form>
        

    </div>

    <!-- EXPENSE RECORDS -->
    <h3>My Expenses</h3>

    <table>
        <tr>
            <th>Description</th>
            <th>Amount (RM)</th>
            <th>Category</th>
            <th>Date</th>
            <th>Edit Expense</th>
        </tr>

        <%
            if (expenses != null && !expenses.isEmpty()) {
                for (Map<String, Object> expense : expenses) {
        %>

        <tr>
            <td><%= expense.get("description") %></td>
            <td><%= expense.get("amount") %></td>
            <td><%= expense.get("category") %></td>
            <td><%= expense.get("expenseDate") %></td>

            <td>

                <form action="EditExpenseServlet"
                      method="POST"
                      class="edit-form">

                    <input type="hidden"
                           name="expenseID"
                           value="<%= expense.get("expenseID") %>">

                    <label>Description:</label>
                    <input type="text"
                           name="description"
                           value="<%= expense.get("description") %>"
                           required>

                    <label>Amount (RM):</label>
                    <input type="number"
                           name="amount"
                           value="<%= expense.get("amount") %>"
                           step="0.01"
                           min="0.01"
                           required>

                    <label>Category:</label>
                    <select name="category" required>
                        <%
                            String currentCategory =
                                String.valueOf(expense.get("category"));

                            String[] categories = {
                                "Food", "Transport", "Education",
                                "Shopping", "Entertainment", "Others"
                            };

                            for (String category : categories) {
                        %>
                            <option value="<%= category %>"
                                <%= category.equals(currentCategory)
                                    ? "selected" : "" %>>
                                <%= category %>
                            </option>
                        <%
                            }
                        %>
                    </select>

                    <label>Date:</label>
                    <input type="date"
                           name="expenseDate"
                           value="<%= expense.get("expenseDate") %>"
                           required>

                    <label>Financial Account:</label>
                    <select name="accountID" required>

                        <%
                            if (accounts != null) {
                                for (Map<String, Object> account : accounts) {
                        %>

                            <option
                                value="<%= account.get("accountID") %>"
                                <%= String.valueOf(account.get("accountID"))
                                    .equals(String.valueOf(expense.get("accountID")))
                                    ? "selected" : "" %>>
                                <%= account.get("accountName") %>
                            </option>

                        <%
                                }
                            }
                        %>

                    </select>

                    <button type="submit" class="update-button">
                        Update
                    </button>

                </form>
<td>

    <form action="EditExpenseServlet" method="POST">
        <!-- Kod Edit Expense awak -->
    </form>

    <form action="DeleteExpenseServlet" method="POST"
          onsubmit="return confirm('Are you sure you want to delete this expense?');">

        <input type="hidden" name="expenseID"
               value="<%= expense.get("expenseID") %>">

        <button type="submit" style="background:#dc3545;">
            Delete
        </button>

    </form>

</td>
            </td>
        </tr>

        <%
                }
            } else {
        %>

        <tr>
            <td colspan="5">No expenses recorded yet.</td>
        </tr>

        <% } %>

    </table>

    <br>
    <a href="dashboard.jsp">← Back to Dashboard</a>

</div>

</body>
</html>
