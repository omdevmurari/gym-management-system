<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trainer Attendance Kiosk</title>
    <style>
        :root {
            --secondary-orange: #ff8c00;
            --secondary-green: #28a745;
            --bg-light: #f4f7f9;
            --shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
        }
        body {
            font-family: 'Inter', sans-serif;
            background-color: var(--bg-light);
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
            margin: 0;
        }
        .container {
            background-color: white;
            padding: 40px;
            border-radius: 15px;
            box-shadow: var(--shadow);
            width: 100%;
            max-width: 400px;
            text-align: center;
            animation: fadeIn 0.5s ease-out;
        }
        h2 {
            color: var(--secondary-orange);
            margin-bottom: 30px;
            border-bottom: 3px solid var(--secondary-orange);
            padding-bottom: 10px;
            font-weight: 700;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 600;
            color: #555;
            font-size: 1.1em;
        }
        input[type="text"] {
            width: 100%;
            padding: 15px;
            border: 2px solid #ccc;
            border-radius: 8px;
            box-sizing: border-box;
            font-size: 1.2em;
            text-align: center;
            transition: border-color 0.3s, transform 0.2s;
        }
        input[type="text"]:focus {
            border-color: var(--secondary-orange);
            outline: none;
            box-shadow: 0 0 8px rgba(255, 140, 0, 0.4);
        }
        .buttons {
            display: flex;
            gap: 10px;
            margin-top: 25px;
        }
        button {
            flex: 1;
            padding: 14px;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 1em;
            cursor: pointer;
            transition: background-color 0.3s, transform 0.2s;
        }
        .btn-check-in {
            background-color: var(--secondary-green);
        }
        .btn-check-out {
            background-color: #dc3545; /* Red */
        }
        .btn-check-in:hover { background-color: #1e7e34; transform: scale(1.05); }
        .btn-check-out:hover { background-color: #c82333; transform: scale(1.05); }
        
        /* Message box styling */
        .message {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-weight: 700;
            animation: fadeIn 0.5s ease-out;
        }
        .message-success { background-color: #d4edda; color: #155724; }
        .message-error { background-color: #f8d7da; color: #721c24; }
        
        .nav-link {
            display: block;
            margin-top: 20px;
            color: #6c757d;
            text-decoration: none;
        }
        
        /* Animations */
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }

        /* Responsiveness */
        @media (max-width: 450px) {
            .container { margin: 20px; padding: 25px; }
            .buttons { flex-direction: column; }
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Trainer Clock-In Kiosk</h2>

    <c:if test="${not empty message}">
        <div class="message <c:if test="${fn:contains(message, 'Success')}">message-success</c:if><c:if test="${fn:contains(message, 'Error')}">message-error</c:if>">
            ${message}
        </div>
    </c:if>

    <form action="trainer-attendance" method="POST">
        <div class="form-group">
            <label for="trainerId">Enter Trainer ID</label>
            <input type="text" id="trainerId" name="trainerId" required autofocus placeholder="e.g., 1">
        </div>

        <div class="buttons">
            <button type="submit" name="action" value="checkIn" class="btn-check-in">
                CLOCK IN
            </button>
            <button type="submit" name="action" value="checkOut" class="btn-check-out">
                CLOCK OUT
            </button>
        </div>
    </form>
    
    <a href="dashboard" class="nav-link">← Go to Dashboard</a>

</div>

</body>
</html>