<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Profile | Settings</title>
    <style>
        :root {
            --primary-blue: #007bff;
            --secondary-orange: #ff8c00;
            --bg-light: #f4f7f9;
            --shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
        }
        body {
            font-family: 'Inter', sans-serif;
            background-color: var(--bg-light);
            padding: 20px;
            color: #333;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }
        .profile-card {
            background-color: white;
            width: 100%;
            max-width: 500px;
            padding: 40px;
            border-radius: 15px;
            box-shadow: var(--shadow);
            text-align: center;
            animation: fadeIn 0.5s ease-out;
        }
        h2 {
            color: var(--primary-blue);
            margin-bottom: 30px;
            border-bottom: 3px solid #6c757d; /* Neutral color for settings */
            padding-bottom: 10px;
            font-weight: 700;
        }
        .info-section {
            text-align: left;
            margin-bottom: 30px;
            padding: 15px;
            border: 1px solid #e0e0e0;
            border-radius: 8px;
            background-color: #fcfcfc;
        }
        .info-section p {
            margin: 10px 0;
            font-size: 1.05em;
        }
        .info-section strong {
            display: inline-block;
            width: 120px;
            color: #6c757d;
            font-weight: 500;
        }
        .status-badge {
            background-color: var(--secondary-orange);
            color: white;
            padding: 4px 10px;
            border-radius: 5px;
            font-size: 0.9em;
            font-weight: 600;
        }
        
        .placeholder-text {
            color: #dc3545;
            font-style: italic;
            margin-top: 15px;
        }

        .btn-back {
            display: inline-block;
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            margin-top: 20px;
            background-color: #6c757d;
            color: white;
            transition: background-color 0.2s, transform 0.2s;
        }
        .btn-back:hover {
            background-color: #5a6268;
            transform: translateY(-1px);
        }

        /* Animations */
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }

        /* Responsiveness */
        @media (max-width: 600px) {
            .profile-card { margin: 20px; padding: 25px; }
            .info-section strong { width: 100%; display: block; }
            .info-section p { font-size: 1em; }
        }
    </style>
</head>
<body>

<div class="profile-card">
    <h2>🔒 User Settings & Admin Profile</h2>
    
    <div class="info-section">
        <h3>Current User Details:</h3>
        <p><strong>Name:</strong> System Admin</p>
        <p><strong>Username:</strong> admin</p>
        <p><strong>Role:</strong> <span class="status-badge">Administrator</span></p>
        <p><strong>Last Login:</strong> Nov 7, 2025 (Placeholder)</p>
    </div>

    <div class="info-section">
        <h3>System Status:</h3>
        <p><strong>System Version:</strong> 1.0 (AJT Mini Project)</p>
        <p><strong>Database:</strong> MySQL (XAMPP)</p>
        <p><strong>Server:</strong> Apache Tomcat</p>
    </div>

<!--    <p class="placeholder-text">
        *Note: Full login and security features are ready for expansion here!*
    </p>-->
    
    <a href="dashboard" class="btn-back">← Back to Dashboard</a>

</div>

</body>
</html>