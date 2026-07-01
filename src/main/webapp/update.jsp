<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type ="hidden" name="operation" value="update"/>
<h1>Update Employee</h1>
<table>
<tr>
    <td>Employee ID</td>
    <td>
        <input type="number" name="empId">
    </td>
</tr>

<tr>
<td>Updated Name</td>
<td><input type="text" name="name"/></td>
</tr>


<tr>
<td>Department</td>
<td><input type="text" name="dept"/></td>
</tr>

<tr>
<td>Updated Designation</td>
<td><input type="text" name="design"/></td>
</tr>

<tr>
<td>Updated Salary</td>
<td><input type="text" name="salary"/></td>
</tr>

</table>
<tr><button type="submit">Update</button></tr>
</form>
</body>
</html>