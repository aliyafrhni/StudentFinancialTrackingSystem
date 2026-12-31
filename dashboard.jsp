<%-- 
    Document   : dashboard
    Created on : 31 Dec 2026, 2:36:50 am
    Author     : User
--%>



<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="javax.servlet.http.HttpSession"%>

<%
    HttpSession userSession = request.getSession(false);

    if (userSession == null || userSession.getAttribute("userID") == null) {
        response.sendRedirect("login.html");
        return;
    }

    String name = (String) userSession.getAttribute("name");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Financial Tracking System</title>
    <meta charset="UTF-8">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f3f6fc;
            color: #26364a;
        }

        .sidebar {
            width: 250px;
            height: 100vh;
            background: #17365d;
            position: fixed;
            left: 0;
            top: 0;
            padding: 30px 20px;
            color: white;
        }

        .logo {
            font-size: 19px;
            font-weight: bold;
            line-height: 1.5;
            margin-bottom: 45px;
        }

        .menu-title {
            font-size: 12px;
            color: #b8cce5;
            margin-bottom: 15px;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .sidebar a {
            display: block;
            color: white;
            text-decoration: none;
            padding: 14px;
            border-radius: 8px;
            margin-bottom: 8px;
            font-size: 14px;
            transition: 0.3s;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: #315783;
        }

        .main {
            margin-left: 250px;
            padding: 35px;
        }

        .topbar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }

        .topbar h2 {
            color: #17365d;
        }

        .user {
            background: white;
            padding: 12px 18px;
            border-radius: 10px;
            font-size: 14px;
            box-shadow: 0 2px 8px rgba(0,0,0,0.04);
        }

        .welcome {
            background: linear-gradient(120deg, #17365d, #3976ad);
            color: white;
            padding: 35px;
            border-radius: 15px;
            margin-bottom: 30px;
        }

        .welcome h1 {
            font-size: 27px;
            margin-bottom: 12px;
        }

        .welcome p {
            color: #e0ebf7;
            line-height: 1.6;
        }

        .section-title {
            color: #17365d;
            margin-bottom: 18px;
            font-size: 20px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 20px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 13px;
            text-decoration: none;
            color: #26364a;
            box-shadow: 0 3px 12px rgba(0,0,0,0.04);
            transition: 0.3s;
            border: 1px solid #edf1f7;
        }

        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 7px 18px rgba(0,0,0,0.09);
        }

        .card-icon {
            width: 48px;
            height: 48px;
            background: #e8f1fb;
            color: #17365d;
            border-radius: 12px;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 23px;
            margin-bottom: 18px;
        }

        .card h3 {
            color: #17365d;
            margin-bottom: 10px;
            font-size: 17px;
        }

        .card p {
            color: #718096;
            font-size: 13px;
            line-height: 1.6;
        }

        .footer {
            margin-top: 45px;
            color: #8a98a9;
            font-size: 12px;
            text-align: center;
        }

        @media (max-width: 700px) {
            .sidebar {
                width: 100%;
                height: auto;
                position: relative;
            }

            .main {
                margin-left: 0;
                padding: 20px;
            }

            .topbar {
                gap: 15px;
                flex-wrap: wrap;
            }
        }
    </style>
</head>

<body>

    <div class="sidebar">

        <div class="logo">
            STUDENT<br>
            FINANCIAL TRACKING
        </div>

        <div class="menu-title">Main Menu</div>

        <a href="dashboard.jsp" class="active">⌂ &nbsp; Dashboard</a>

        <a href="ManageAccountServlet">▣ &nbsp; Manage Account</a>

        <a href="ManageExpenseServlet">↗ &nbsp; Manage Expenses</a>

        <a href="#">＋ &nbsp; Manage Income</a>

        <a href="#">▤ &nbsp; Monthly Budget</a>

        <a href="#">▥ &nbsp; Financial Report</a>

        <div style="margin-top: 50px;">
            <div class="menu-title">Account</div>
            <a href="LogoutServlet">⇥ &nbsp; Logout</a>
        </div>

    </div>

    <div class="main">

        <div class="topbar">

            <h2>Dashboard</h2>

            <div class="user">
                Welcome, <strong><%= name %></strong>
            </div>

        </div>

        <div class="welcome">

            <h1>Hello, <%= name %>!</h1>

            <p>
                Welcome to your Student Financial Tracking System.
                Manage your personal financial information easily
                and keep track of your finances.
            </p>

        </div>

        <h2 class="section-title">Manage Your Finances</h2>

        <div class="cards">

            <a href="ManageAccountServlet" class="card">

                <div class="card-icon">▣</div>

                <h3>Manage Account</h3>

                <p>
                    View and manage your personal information
                    and financial accounts.
                </p>

            </a>

            <a href="ManageExpenseServlet" class="card">

                <div class="card-icon">↗</div>

                <h3>Manage Expenses</h3>

                <p>
                    Record, update and manage your daily expenses.
                </p>

            </a>

            <a href="#" class="card">

                <div class="card-icon">＋</div>

                <h3>Manage Income</h3>

                <p>
                    Keep track of your income and allowance.
                </p>

            </a>

            <a href="#" class="card">

                <div class="card-icon">▤</div>

                <h3>Monthly Budget</h3>

                <p>
                    Organise your monthly financial budget.
                </p>

            </a>

            <a href="#" class="card">

                <div class="card-icon">▥</div>

                <h3>Financial Report</h3>

                <p>
                    View summaries of your financial activities.
                </p>

            </a>

        </div>

        <div class="footer">
            Student Financial Tracking System © 2026
        </div>

    </div>

</body>
</html>
