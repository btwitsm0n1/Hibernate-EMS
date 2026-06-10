<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>All Employees</title>
</head>
<body>
    <h2>All Employees with Department Details</h2>
    <table border="1">
        <tr>
            <th>Employee ID</th>
            <th>Employee Name</th>
            <th>Department ID</th>
            <th>Department Name</th>
        </tr>
        <c:forEach var="emp" items="${employees}">
            <tr>
                <td>${emp.eid}</td>
                <td>${emp.empName}</td>
                <td>${emp.department.id}</td>
                <td>${emp.department.name}</td>
            </tr>
        </c:forEach>
    </table>
    <br/>
    <a href="index.jsp">Back</a>
</body>
</html>