<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ page import="com.wipro.employee.entity.Employee"%>
   <%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% ArrayList<Employee> list  = (ArrayList<Employee>) request.getAttribute("fetchAll"); 
if(list == null || list.size()==0){
%>
<h1>NO MATCHING RECORDS!</h1>

<%
}else {
%>
<table>

<tr>
<th style="border:solid black 2px">EmpId</th>
<th style="border:solid black 2px">Name</th>
<th style="border:solid black 2px">Department</th>
<th style="border:solid black 2px">Designation</th>
<th style="border:solid black 2px">Salary</th>
</tr>

<%
for(Employee emp : list){ %>

<tr>
<td style="border:solid black 2px"><%=emp.getEmpId() %></td>
<td style="border:solid black 2px"><%=emp.getName() %></td>
<td style="border:solid black 2px"><%=emp.getDept() %></td>
<td style="border:solid black 2px"><%=emp.getDesignation() %></td>
<td style="border:solid black 2px"><%=emp.getSalary()%></td>
</tr>

<%
}%>
</table>
<%} %>
</body>
</html>