<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Add Employee</title></head>
<body>
    <h2>Add Employee</h2>
    <form action="AddEmployeeServlet" method="post">
        Name: <input type="text" name="empName" required><br>
        Department ID: <input type="text" name="deptId" required><br>
        <input type="submit" value="Add Employee">
    </form>
    <a href="index.jsp">Back</a>
</body>
</html>