<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h2>Product Form</h2>

<form action="add" method="post">

    <label><spring:message code="product.id"/></label>
    <input type="text" name="pid"/><br><br>

    <label><spring:message code="product.name"/></label>
    <input type="text" name="prodName"/><br><br>

    <label><spring:message code="product.price"/></label>
    <input type="text" name="price"/><br><br>

    <label><spring:message code="product.quantity"/></label>
    <input type="text" name="quantity"/><br><br>

    <input type="submit" value="Save"/>
</form>
</body>
</html>