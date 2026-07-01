<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Add Employee</h1>
<form action="${pageContext.request.contextPath}/MainServlet" method="post">
<input type ="hidden" name="operation" value="insert"/>

<table>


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

<tr> <button type ="submit">Save</button></tr>
</form>
</body>
</html>