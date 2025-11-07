<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>GMS Dashboard</title>
    <style>
        :root {
            --primary-blue: #007bff;
            --secondary-green: #28a745;
            --secondary-orange: #ff8c00;
            --bg-light: #f4f7f9;
            --shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }
        body {
            font-family: 'Inter', sans-serif;
            background-color: var(--bg-light);
            padding: 30px;
            color: #333;
        }
        .container {
            max-width: 1000px;
            margin: 0 auto;
            text-align: center;
        }
        h1 {
            color: var(--primary-blue);
            margin-bottom: 40px;
            font-size: 2.5em;
            font-weight: 700;
        }
        .stats-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 30px;
            margin-bottom: 50px;
        }
        .stat-card {
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: var(--shadow);
            transition: transform 0.3s ease, box-shadow 0.3s ease;
            position: relative;
            overflow: hidden;
        }
        .stat-card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
        }
        .stat-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 5px;
            background: var(--primary-blue);
            transform: translateY(-5px);
            transition: transform 0.3s ease-out;
        }
        .stat-card:hover::before {
            transform: translateY(0);
        }
        .stat-value {
            font-size: 3em;
            font-weight: 800;
            color: var(--primary-blue);
            margin-bottom: 5px;
            animation: fadeIn 1s ease-out;
        }
        .stat-label {
            font-size: 1.1em;
            color: #666;
            font-weight: 500;
        }
        
        /* Navigation Grid */
        .nav-grid {
            display: grid;
            grid-template-columns: repeat(3, 1fr);
            gap: 20px;
        }
        .nav-link-card {
            display: block;
            background: white;
            padding: 20px;
            border-radius: 12px;
            text-decoration: none;
            color: #333;
            font-weight: 600;
            font-size: 1.1em;
            box-shadow: var(--shadow);
            transition: background-color 0.2s ease, transform 0.2s ease;
            border-bottom: 4px solid #ccc;
        }
        .nav-link-card:nth-child(1) { border-bottom-color: var(--primary-blue); }
        .nav-link-card:nth-child(2) { border-bottom-color: var(--secondary-orange); }
        .nav-link-card:nth-child(3) { border-bottom-color: var(--secondary-green); }
        .nav-link-card:nth-child(4) { border-bottom-color: #007bff; }
        .nav-link-card:nth-child(5) { border-bottom-color: #28a745; }
        
        .nav-link-card:hover {
            background-color: #e9eff5;
            transform: translateY(-2px);
        }
        
        /* Message Styling */
        .message {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 20px;
            font-weight: 600;
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        
        /* Keyframe Animation */
        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(10px); }
            to { opacity: 1; transform: translateY(0); }
        }
    </style>
</head>
<body>

<div class="container">
    <h1>Gym Management Dashboard 📊</h1>

    <c:if test="${not empty errorMessage}">
        <div class="message">${errorMessage}</div>
    </c:if>

    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-value">${totalMembers}</div>
            <div class="stat-label">Total Active Members</div>
        </div>
        <div class="stat-card" style="--primary-blue: var(--secondary-orange);">
            <div class="stat-value">${totalTrainers}</div>
            <div class="stat-label">Total Assigned Trainers</div>
        </div>
    </div>

    <h2>Quick Access Links</h2>
    <div class="nav-grid">
        <a href="members" class="nav-link-card">
            👤 Member List & Management
        </a>
        
        <a href="trainers" class="nav-link-card">
            🏋️ Trainer List & Management
        </a>

        <a href="attendance" class="nav-link-card" style="grid-column: span 1;">
            🟢 Member Check-In Kiosk
        </a>

        <a href="trainer-attendance" class="nav-link-card">
            🟠 Trainer Clock-In Kiosk
        </a>
        
        <a href="userProfile.jsp" class="nav-link-card" style="border-bottom-color: #6c757d;">
            🔒 User Profile / Settings
        </a>
    </div>
</div>

</body>
</html>