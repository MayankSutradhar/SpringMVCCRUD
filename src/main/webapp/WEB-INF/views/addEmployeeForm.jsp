<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
	<jsp:include page="/index.jsp" />
	<h2>Add New Employee</h2>
	<form:form action="/SpringMVCCRUD/saveEmp" method="post"
		modelAttribute="employee">
		<table>
			<tr>
				<td></td>
				<td><form:input path="empId" /></td>
			</tr>
			<tr>
				<td>Name :</td>
				<td><form:input path="empName" /></td>
			</tr>
			<tr>
				<td>Designation :</td>
				<td><form:input path="designation" /></td>
			</tr>
			<tr>
				<td>Salary :</td>
				<td><form:input path="salary" /></td>
			</tr>
			<tr>
				<td></td>
				<td><input type="submit" value="Save Employee" /></td>
			</tr>
		</table>
	</form:form>
</body>
</html>