<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Show Employee</h1>
<form action ="MainServlet" method="post">
<input type ="hidden" name="operation" value="fetchById"/>

<table>

<tr>
    <td>Employee ID</td>
    <td>
        <input type="number" name="empId">
    </td>
</tr>

<tr>
<td>EmployeeName</td>
<td><input type="text" name="name"/></td>
</tr>

<tr>
<td>Department</td>
<td><input type="text" name="dept"/></td>
</tr>

<tr>
<td>Designation</td>
<td><input type="text" name="design"/></td>
</tr>

<tr>
<td>Salary</td>
<td><input type="text" name="salary"/></td>
</tr>
</table>

<tr> <button type ="submit">View</button></tr>
</form>
</body>
</html>