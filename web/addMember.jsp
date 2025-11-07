<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add New Member</title>
    <style>
        :root {
            --primary-blue: #007bff;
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
            max-width: 500px;
            animation: fadeIn 0.5s ease-out;
        }
        h2 {
            color: var(--primary-blue);
            text-align: center;
            margin-bottom: 30px;
            border-bottom: 3px solid var(--primary-blue);
            padding-bottom: 10px;
        }
        .form-group {
            margin-bottom: 20px;
            animation: slideIn 0.5s ease-out;
            animation-delay: var(--delay);
            animation-fill-mode: both;
        }
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: 600;
            color: #555;
        }
        input[type="text"], input[type="email"], input[type="tel"], select {
            width: 100%;
            padding: 12px;
            border: 1px solid #ccc;
            border-radius: 8px;
            box-sizing: border-box;
            transition: border-color 0.3s;
        }
        input:focus, select:focus {
            border-color: var(--primary-blue);
            outline: none;
            box-shadow: 0 0 5px rgba(0, 123, 255, 0.5);
        }
        button {
            width: 100%;
            padding: 14px;
            background-color: var(--primary-blue);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 1.1em;
            font-weight: 700;
            cursor: pointer;
            transition: background-color 0.2s, transform 0.2s;
            margin-top: 10px;
        }
        button:hover {
            background-color: #0056b3;
            transform: translateY(-2px);
        }
        .action-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            color: #6c757d;
            text-decoration: none;
            font-weight: 600;
        }

        /* Animations */
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
        @keyframes slideIn { from { opacity: 0; transform: translateY(10px); } to { opacity: 1; transform: translateY(0); } }

        /* Responsiveness */
        @media (max-width: 600px) {
            .container {
                margin: 20px;
                padding: 25px;
            }
            h2 {
                font-size: 1.5em;
            }
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Enroll New Member</h2>

    <form action="AddMember" method="POST">

        <div class="form-group" style="--delay: 0.1s;">
            <label for="name">Full Name</label>
            <input type="text" id="name" name="name" required placeholder="John Doe">
        </div>

        <div class="form-group" style="--delay: 0.2s;">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" required placeholder="john.doe@example.com">
        </div>

        <div class="form-group" style="--delay: 0.3s;">
            <label for="phone">Phone Number</label>
            <input type="tel" id="phone" name="phone" placeholder="(555) 123-4567">
        </div>

        <div class="form-group" style="--delay: 0.4s;">
            <label for="plan">Membership Plan</label>
            <select id="plan" name="plan" required>
                <option value="">-- Select a Plan --</option>
                <option value="Basic">Basic (Monthly)</option>
                <option value="Premium">Premium (Quarterly)</option>
                <option value="Gold">Gold (Annual)</option>
            </select>
        </div>
        
        <div class="form-group" style="--delay: 0.5s;">
            <label for="trainerId">Assign Trainer</label>
            <select id="trainerId" name="trainerId">
                <option value="0">-- No Trainer Assigned --</option>
                
                <c:if test="${not empty trainerList}">
                    <c:forEach var="trainer" items="${trainerList}">
                        <option value="${trainer.trainerId}">${trainer.name} (${trainer.specialization})</option>
                    </c:forEach>
                </c:if>
            </select>
        </div>

        <button type="submit" style="--delay: 0.6s;">Add New Member</button>
    </form>

    <a href="members" class="action-link">← View Member List</a>

</div>

</body>
</html> 