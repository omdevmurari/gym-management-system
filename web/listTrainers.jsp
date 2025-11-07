<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Trainer List Management</title>
    <style>
        :root {
            --primary-blue: #007bff;
            --secondary-orange: #ff8c00; /* Theme color for trainers */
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
            max-width: 1000px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: var(--shadow);
            animation: fadeIn 0.5s ease-out;
        }
        h2 {
            color: var(--secondary-orange);
            text-align: center;
            margin-bottom: 30px;
            border-bottom: 3px solid var(--secondary-orange);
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
            min-width: 600px; /* Ensures table doesn't collapse too much */
            border-collapse: collapse;
        }
        th, td {
            padding: 14px 15px;
            border: 1px solid #e0e0e0;
            text-align: left;
        }
        th {
            background-color: var(--secondary-orange);
            color: white;
            font-weight: 600;
        }
        tr:nth-child(even) {
            background-color: #fffaf0;
        }
        tr:hover {
            background-color: #ffeccf;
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
        .btn-add { background-color: var(--secondary-orange); color: white; }
        .btn-edit { background-color: #ffc107; color: #333; }
        .btn-delete { background-color: #dc3545; color: white; }
        .btn:hover { transform: translateY(-1px); }
        .message { /* Styling for success/error messages */
            padding: 15px; border-radius: 8px; margin-bottom: 20px; font-weight: 600; text-align: center;
            background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb;
        }
        /* Animations */
        @keyframes fadeIn { from { opacity: 0; } to { opacity: 1; } }
        /* Responsive adjustments */
        @media (max-width: 768px) {
            .container { padding: 15px; }
            h2 { font-size: 1.8em; }
            .table-wrapper { overflow-x: scroll; }
        }
    </style>
    <script>
        function confirmDelete(id, name) {
            if (confirm("Are you sure you want to delete trainer: " + name + " (ID: " + id + ")?")) {
                window.location.href = "trainers?action=delete&id=" + id;
            }
        }
    </script>
</head>
<body>

<div class="container">
    <h2>🏋️ Trainer Management</h2>

    <div class="nav-buttons">
        <a href="trainers?action=new" class="btn btn-add">Enroll New Trainer</a>
        <a href="dashboard" class="btn" style="background-color: #6c757d; color: white;">← Dashboard</a>
    </div>

    <c:if test="${not empty message}">
        <div class="message">${message}</div>
    </c:if>

    <c:choose>
        <c:when test="${empty trainerList}">
            <div style="text-align:center; padding: 40px; color: #6c757d;">No trainers found. Use the 'Enroll New Trainer' button above.</div>
        </c:when>
        
        <c:otherwise>
            <div class="table-wrapper">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Specialization</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="trainer" items="${trainerList}">
                            <tr>
                                <td>${trainer.trainerId}</td>
                                <td><span style="font-weight: 600;">${trainer.name}</span></td>
                                <td>${trainer.specialization}</td>
                                <td>${trainer.email}</td>
                                <td>${trainer.phone}</td>
                                
                                <td class="action-cell">
                                    <a href="trainers?action=edit&id=${trainer.trainerId}" class="btn btn-edit">Edit</a>
                                    <button onclick="confirmDelete(${trainer.trainerId}, '${trainer.name}')" class="btn btn-delete">Delete</button>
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