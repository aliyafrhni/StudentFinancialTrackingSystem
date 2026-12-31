<%-- 
    Document   : register
    Created on : 31 Dec 2026, 2:07:22 am
    Author     : User
--%>


<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Create Account - Student Financial Tracking System</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f1f4f9;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .register-container {
            background: white;
            width: 400px;
            padding: 35px 40px;
            border-radius: 15px;
            box-shadow: 0 5px 20px rgba(0,0,0,0.08);
        }

        .logo {
            width: 65px;
            height: 65px;
            background: #263b59;
            color: white;
            border-radius: 15px;
            display: flex;
            justify-content: center;
            align-items: center;
            font-size: 30px;
            margin: 0 auto 15px;
        }

        h2 {
            text-align: center;
            color: #263b59;
            font-size: 21px;
            margin-bottom: 8px;
        }

        .subtitle {
            text-align: center;
            color: #888;
            font-size: 13px;
            margin-bottom: 25px;
        }

        label {
            display: block;
            color: #333;
            font-size: 14px;
            margin-bottom: 8px;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 7px;
            margin-bottom: 17px;
            font-size: 14px;
        }

        input:focus {
            outline: none;
            border-color: #263b59;
        }

        button {
            width: 100%;
            padding: 13px;
            background: #263b59;
            color: white;
            border: none;
            border-radius: 7px;
            font-size: 15px;
            cursor: pointer;
        }

        button:hover {
            background: #38577f;
        }

        .login {
            text-align: center;
            margin-top: 22px;
            font-size: 13px;
            color: #777;
        }

        .login a {
            color: #263b59;
            font-weight: bold;
            text-decoration: none;
        }

        .login a:hover {
            text-decoration: underline;
        }
    </style>
</head>

<body>

    <div class="register-container">

        <div class="logo">💰</div>

        <h2>Create Account</h2>

        <p class="subtitle">
            Join Student Financial Tracking System.
        </p>

        <form action="RegisterServlet" method="post">

            <label>Full Name</label>
            <input type="text" name="name"
                   placeholder="Enter your full name" required>

            <label>Email Address</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>

            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Create your password" required>

            <button type="submit">CREATE ACCOUNT</button>

        </form>

        <div class="login">
            Already have an account?
            <a href="login.jsp">Login</a>
        </div>

    </div>

</body>
</html>
