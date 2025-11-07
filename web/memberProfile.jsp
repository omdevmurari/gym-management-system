<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<jsp:useBean id="member" scope="request" type="com.gym.model.Member"/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile: ${member.name}</title>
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
            max-width: 600px;
            padding: 40px;
            border-radius: 15px;
            box-shadow: var(--shadow);
            text-align: center;
        }
        h2 {
            color: var(--primary-blue);
            margin-bottom: 30px;
            border-bottom: 3px solid var(--primary-blue);
            padding-bottom: 10px;
            font-weight: 700;
        }
        .detail-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
            text-align: left;
            margin-bottom: 30px;
        }
        .detail-item {
            padding: 15px;
            border-bottom: 1px dashed #ddd;
        }
        .detail-item strong {
            display: block;
            font-size: 0.9em;
            color: #6c757d;
            margin-bottom: 4px;
        }
        .detail-value {
            font-size: 1.1em;
            color: #333;
            font-weight: 500;
        }
        .trainer-assignment {
            padding: 15px 20px;
            border-radius: 8px;
            margin-top: 15px;
            font-weight: 600;
            background-color: #fff3e0;
            border: 1px solid var(--secondary-orange);
            color: var(--secondary-orange);
        }
        .btn-back, .btn-edit {
            display: inline-block;
            padding: 10px 20px;
            border-radius: 8px;
            text-decoration: none;
            font-weight: 600;
            margin-top: 20px;
            transition: background-color 0.2s, transform 0.2s;
        }
        .btn-back {
            background-color: #6c757d;
            color: white;
            margin-right: 15px;
        }
        .btn-edit {
            background-color: #ffc107;
            color: #333;
        }
        .btn-back:hover, .btn-edit:hover {
            transform: translateY(-1px);
        }
    </style>
</head>
<body>

<div class="profile-card">
    <h2>Member Profile: ${member.name}</h2>
    
    <div class="detail-grid">
        
        <div class="detail-item">
            <strong>Member ID</strong>
            <span class="detail-value">${member.memberId}</span>
        </div>
        
        <div class="detail-item">
            <strong>Membership Plan</strong>
            <span class="detail-value">${member.membershipPlan}</span>
        </div>

        <div class="detail-item">
            <strong>Email Address</strong>
            <span class="detail-value">${member.email}</span>
        </div>
        
        <div class="detail-item">
            <strong>Phone Number</strong>
            <span class="detail-value">${member.phone}</span>
        </div>
        
        <div class="detail-item" style="grid-column: span 2;">
            <strong>Join Date</strong>
            <span class="detail-value">${member.formattedJoinDate}</span>
        </div>

    </div>

    <div class="trainer-assignment">
        <strong>Assigned Trainer:</strong>
        <c:choose>
            <c:when test="${not empty member.trainerName}">
                ${member.trainerName} (ID: ${member.trainerId})
            </c:when>
            <c:otherwise>
                [ Trainer Unassigned ]
            </c:otherwise>
        </c:choose>
    </div>
    
    <a href="members" class="btn-back">← Back to List</a>
    <a href="members?action=edit&id=${member.memberId}" class="btn-edit">Edit Profile</a>

</div>

</body>
</html>