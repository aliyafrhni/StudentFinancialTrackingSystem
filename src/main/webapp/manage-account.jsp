<%-- 
    Document   : manage-account
    Created on : 31 Dec 2026, 2:43:36 am
    Author     : User
--%>


<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Map"%>

<%
    if (session.getAttribute("userID") == null) {
        response.sendRedirect("login.html");
        return;
    }

    String userName = (String) request.getAttribute("userName");
    String userEmail = (String) request.getAttribute("userEmail");

    ArrayList<Map<String, Object>> accounts =
            (ArrayList<Map<String, Object>>) request.getAttribute("accounts");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Account</title>
    <meta charset="UTF-8">

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f3f6fc;
            margin: 0;
            color: #26334d;
        }

        header {
            background: #172b4d;
            color: white;
            padding: 20px 8%;
        }

        .container {
            padding: 35px 8%;
        }

        .card {
            background: white;
            padding: 25px;
            margin-bottom: 25px;
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.05);
        }

        h2 {
            color: #172b4d;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }

        th {
            background: #dceaff;
        }

        .back {
            color: #172b4d;
            text-decoration: none;
        }
    </style>
</head>

<body>

<header>
    <h2>Student Financial Tracking System</h2>
</header>

<div class="container">

    <a class="back" href="dashboard.jsp">← Back to Dashboard</a>

    <div class="card">
        <h2>Personal Information</h2>

        <p><strong>Name:</strong> <%= userName %></p>
        <p><strong>Email:</strong> <%= userEmail %></p>
    </div>

    
<div class="card">
    <h2>Add Financial Account</h2>

    <form action="AddAccountServlet" method="POST">

        <label>Account Name:</label><br>
        <input type="text" name="accountName"
               placeholder="e.g. My Savings" required>
        <br><br>

        <label>Account Type:</label><br>
        <select name="accountType" required>
            <option value="">Select Account Type</option>
            <option value="Cash">Cash</option>
            <option value="Bank">Bank</option>
            <option value="E-wallet">E-wallet</option>
        </select>
        <br><br>

        <label>Initial Balance (RM):</label><br>
        <input type="number" name="balance"
               step="0.01" min="0" value="0.00" required>
        <br><br>

        <button type="submit">Add Account</button>

    </form>
</div>

    <div class="card">
        <h2>My Financial Accounts</h2>

        <table>
            <tr>
                <th>Account Name</th>
                <th>Account Type</th>
                <th>Balance (RM)</th>
                <th>Action</th>
            </tr>

            <%
                if (accounts != null && !accounts.isEmpty()) {
                    for (Map<String, Object> account : accounts) {
            %>

            
<tr>
    <td><%= account.get("accountName") %></td>
    <td><%= account.get("accountType") %></td>
    <td><%= account.get("balance") %></td>

    <td>
        <form action="EditAccountServlet" method="POST">

            <input type="hidden" name="accountID"
                   value="<%= account.get("accountID") %>">

            <input type="text" name="accountName"
                   value="<%= account.get("accountName") %>" required>

            <select name="accountType" required>
                <option value="Cash"
                    <%= "Cash".equals(account.get("accountType")) ? "selected" : "" %>>
                    Cash
                </option>

                <option value="Bank"
                    <%= "Bank".equals(account.get("accountType")) ? "selected" : "" %>>
                    Bank
                </option>

                <option value="E-wallet"
                    <%= "E-wallet".equals(account.get("accountType")) ? "selected" : "" %>>
                    E-wallet
                </option>
            </select>

            <input type="number" name="balance"
                   value="<%= account.get("balance") %>"
                   step="0.01" min="0" required>

            <button type="submit">Update</button>

        </form>
        <form action="DeleteAccountServlet" method="POST"
      onsubmit="return confirm('Are you sure you want to delete this account?');">
    <input type="hidden" name="accountID"
           value="<%= account.get("accountID") %>">
    <button type="submit">Delete</button>
       </form>
    </td>
</tr>


            <%
                    }
                } else {
            %>

            <tr>
                <td colspan="3">No financial accounts added yet.</td>
            </tr>

            <%
                }
            %>

        </table>
    </div>

</div>

</body>
</html>
