<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Member List Management</title>
    <style>
        :root {
            --primary-blue: #007bff;
            --secondary-orange: #ff8c00;
            --bg-light: #f4f7f9;
            --shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
        }
        body {
            font-family: 'Inter', sans-serif;
            background-color: var(--bg-light);
            padding: 20px;
            color: #333;
        }
        .container {
            max-width: 1200px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: var(--shadow);
            animation: fadeIn 0.5s ease-out;
        }
        h2 {
            color: var(--primary-blue);
            text-align: center;
            margin-bottom: 30px;
            border-bottom: 3px solid var(--primary-blue);
            padding-bottom: 10px;
            font-weight: 700;
        }
        .nav-buttons {
            display: flex;
            gap: 15px;
            margin-bottom: 25px;
            flex-wrap: wrap;
        }
        .table-wrapper {
            overflow-x: auto;
            border-radius: 8px;
            border: 1px solid #e0e0e0;
        }
        table {
            width: 100%;
            min-width: 900px; /* Ensures table doesn't collapse too much */
            border-collapse: collapse;
        }
        th, td {
            padding: 14px 15px;
            border: 1px solid #e0e0e0;
            text-align: left;
        }
        th {
            background-color: var(--primary-blue);
            color: white;
            font-weight: 600;
        }
        tr:nth-child(even) {
            background-color: #f8faff;
        }
        tr:hover {
            background-color: #eaf3ff;
            transition: background-color 0.3s;
        }
        .action-cell {
            text-align: center;
            white-space: nowrap;
        }
        .btn {
            display: inline-block;
            padding: 8px 10px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: 600;
            margin: 2px;
            transition: background-color 0.2s, transform 0.2s;
            cursor: pointer;
            border: none;
        }
        .btn-add { background-color: #28a745; color: white; }
        .btn-edit { background-color: #ffc107; color: #333; }
        .btn-delete { background-color: #dc3545; color: white; }
        .btn-profile { background-color: #17a2b8; color: white; }
        .btn:hover { transform: translateY(-1px); }
        .message { /* Styling for success/error messages */
            padding: 15px; border-radius: 8px; margin-bottom: 20px; font-weight: 600; text-align: center;
            background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb;
        }
        /* Animations */
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
        /* Responsive adjustments */
        @media (max-width: 950px) {
            .container { padding: 15px; }
            h2 { font-size: 1.8em; }
            /* Force scrolling for tables on smaller screens */
            .table-wrapper { overflow-x: scroll; }
        }
    </style>
    <script>
        function confirmDelete(id, name) {
            if (confirm("Are you sure you want to delete member: " + name + " (ID: " + id + ")?")) {
                window.location.href = "members?action=delete&id=" + id;
            }
        }
    </script>
</head>
<body>

<div class="container">
    <h2>👤 Member Management</h2>

    <div class="nav-buttons">
        <a href="members?action=new" class="btn btn-add">Enroll New Member</a>
        <a href="dashboard" class="btn" style="background-color: #6c757d; color: white;">← Dashboard</a>
    </div>

    <c:if test="${not empty message}">
        <div class="message">${message}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty memberList}">
            <div style="text-align:center; padding: 40px; color: #6c757d;">No members found.</div>
        </c:when>
        
        <c:otherwise>
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Plan</th>
                            <th>Assigned Trainer</th> 
                            <th>Joined</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="member" items="${memberList}">
                            <tr>
                                <td>${member.memberId}</td>
                                <td>${member.name}</td>
                                <td>${member.email}</td>
                                <td><span style="font-weight: 600;">${member.membershipPlan}</span></td>
                                
                                <td>
                                    <c:choose>
                                        <c:when test="${not empty member.trainerName}">
                                            <span style="font-weight: 600; color: var(--secondary-orange);">${member.trainerName}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span style="color: #6c757d;">Unassigned</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                
                                <td>${member.formattedJoinDate}</td>
                                
                                <td class="action-cell">
                                    <a href="members?action=profile&id=${member.memberId}" class="btn btn-profile">Profile</a>
                                    <a href="members?action=edit&id=${member.memberId}" class="btn btn-edit">Edit</a>
                                    <button onclick="confirmDelete(${member.memberId}, '${member.name}')" class="btn btn-delete">Delete</button>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:otherwise>
    </c:choose>
</div>

</body>
</html>