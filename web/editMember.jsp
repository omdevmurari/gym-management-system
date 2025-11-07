<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:useBean id="member" scope="request" type="com.gym.model.Member"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Member - ${member.name}</title>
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
        .member-id-display {
            text-align: center;
            margin-bottom: 20px;
            font-size: 0.9em;
            color: #666;
        }
        
        /* Animations */
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }

        /* Responsiveness */
        @media (max-width: 600px) {
            .container { margin: 20px; padding: 25px; }
            h2 { font-size: 1.5em; }
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Edit Member: ${member.name}</h2>
    
    <div class="member-id-display">
        Member ID: <strong>${member.memberId}</strong> | Joined: ${member.formattedJoinDate}
    </div>

    <form action="members" method="POST">
        
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="${member.memberId}" required>

        <div class="form-group">
            <label for="name">Full Name</label>
            <input type="text" id="name" name="name" value="${member.name}" required>
        </div>

        <div class="form-group">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" value="${member.email}" required>
        </div>

        <div class="form-group">
            <label for="phone">Phone Number</label>
            <input type="tel" id="phone" name="phone" value="${member.phone}">
        </div>

        <div class="form-group">
            <label for="plan">Membership Plan</label>
            <select id="plan" name="plan" required>
                <option value="Basic" <c:if test="${member.membershipPlan eq 'Basic'}">selected</c:if>>Basic (Monthly)</option>
                <option value="Premium" <c:if test="${member.membershipPlan eq 'Premium'}">selected</c:if>>Premium (Quarterly)</option>
                <option value="Gold" <c:if test="${member.membershipPlan eq 'Gold'}">selected</c:if>>Gold (Annual)</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="trainerId">Assign Trainer</label>
            <select id="trainerId" name="trainerId">
                <option value="0">-- No Trainer Assigned --</option>
                
                <c:if test="${not empty trainerList}">
                    <c:forEach var="trainer" items="${trainerList}">
                        <option value="${trainer.trainerId}" <c:if test="${member.trainerId == trainer.trainerId}">selected</c:if>>
                            ${trainer.name} (${trainer.specialization})
                        </option>
                    </c:forEach>
                </c:if>
            </select>
        </div>

        <button type="submit">Save Changes</button>
    </form>

    <a href="members" class="action-link">← Cancel and View List</a>

</div>

</body>
</html>