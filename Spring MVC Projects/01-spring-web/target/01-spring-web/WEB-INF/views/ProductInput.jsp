<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form:form modelAttribute="prod">
<label>ID</label>
<form:input path="id"/>
<br>

<label>NAME</label>
<form:input path="name"/>
<br>

<label>PRICE</label>
<form:input path="price"/>
<br>

<input type="submit" value="SHOW">
</form:form>
</body>
</html>