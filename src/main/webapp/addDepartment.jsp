<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Add Department</title></head>
<body>
    <h2>Add Department</h2>
    <form action="AddDepartmentServlet" method="post">
        Department Name: <input type="text" name="deptName" required><br>
        <input type="submit" value="Add Department">
    </form>
    <a href="index.jsp">Back</a>
</body>
</html>