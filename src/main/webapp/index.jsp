<!DOCTYPE html>
<html>
<head>
    <title>Employee Management Portal</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: Segoe UI, Arial, sans-serif;
            background: url("https://images.unsplash.com/photo-1573167243872-43c6433b9d40?auto=format&fit=crop&w=1600&q=80");
            background-size: cover;
            background-position: center;
            backdrop-filter: blur(3px);
        }

        /* Transparent dark overlay for professional tone */
        .overlay {
            background: rgba(0, 0, 0, 0.45);
            height: 100vh;
            width: 100%;
            position: fixed;
            top: 0;
            left: 0;
        }

        /* Header */
        .header {
            background: rgba(0, 0, 0, 0.65);
            color: white;
            text-align: center;
            padding: 20px;
            font-size: 30px;
            font-weight: bold;
            letter-spacing: 1px;
        }

        /* Navigation Bar */
        .navbar {
            display: flex;
            justify-content: center;
            background: rgba(255, 255, 255, 0.12);
            backdrop-filter: blur(4px);
        }

        .navbar a {
            color: white;
            padding: 14px 23px;
            text-decoration: none;
            font-size: 17px;
            font-weight: 600;
            transition: 0.35s;
        }

        .navbar a:hover {
            background: rgba(255, 255, 255, 0.15);
            border-bottom: 3px solid #10a6ff;
        }

        /* Content Form Box */
        .container {
            width: 420px;
            margin: 45px auto;
            background: rgba(255, 255, 255, 0.18);
            border-radius: 14px;
            padding: 35px 40px;
            backdrop-filter: blur(8px);
            box-shadow: 0 0 25px rgba(0, 0, 0, 0.45);
        }

        .container h2 {
            text-align: center;
            margin-bottom: 22px;
            color: white;
            font-size: 26px;
            letter-spacing: 1px;
        }

        label {
            font-size: 15px;
            font-weight: 600;
            color: white;
        }

        input[type="number"],
        input[type="text"] {
            width: 100%;
            padding: 11px;
            margin: 10px 0 18px 0;
            border: none;
            border-radius: 6px;
            font-size: 15px;
            background: rgba(255, 255, 255, 0.85);
        }

        input[type="submit"] {
            width: 100%;
            padding: 12px;
            border: none;
            background: linear-gradient(135deg,#007bff,#009ffd);
            color: white;
            font-size: 18px;
            font-weight: 600;
            border-radius: 6px;
            cursor: pointer;
            transition: 0.3s;
        }

        input[type="submit"]:hover {
            background: linear-gradient(135deg, #005dcc, #007bd6);
        }

        /* Footer */
        .footer {
            margin-top: 30px;
            text-align: center;
            font-size: 13px;
            color: white;
            opacity: 0.9;
        }
    </style>
</head>

<body>
<div class="overlay"></div>

<div class="header">Employee Management Portal</div>

<div class="navbar">
    <a href="index.html">Add Employee</a>
    <a href="update.html">Update Employee</a>
    <a href="delete.html">Delete Employee</a>
    <a href="getAll">View All Employees</a>
</div>

<div class="container">
    <h2>Add Employee</h2>

    <form action="add" method="post">
        <label>Employee ID</label>
        <input type="number" name="id" required>

        <label>Name</label>
        <input type="text" name="name" required>

        <input type="submit" value="Submit">
    </form>
</div>

<div class="footer">
    © 2025 Employee Management System | Designed for Corporate Web Solutions
</div>

</body>
</html>
