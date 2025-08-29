<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored = "false" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<jsp:include page="/index.jsp"/>
	<div style="width: 80%;align-items: center;display: inline-block;margin-left: 150px;" align="center">
		<h2>Employee Details List</h2>
		<table style="width: 100%;text-align: center;" align="center" border="1">
			<tr>
				<th>Id</th>
				<th>Name</th>
				<th>Designation</th>
				<th>Salary</th>
				<th>Edit</th>
				<th>Delete</th>
			</tr>
			<c:forEach items="${empList}" var="emp">
				<tr>
					<td>${emp.empId }</td>
					<td>${emp.empName }</td>
					<td>${emp.designation }</td>
					<td>${emp.salary }</td>
					<td><a href="empEdit/${emp.empId }">Edit</a></td>
					<td><a href="empDelete/${emp.empId }">Delete</a></td>
				</tr>
			</c:forEach>
		</table>
	</div>
</body>
</html>