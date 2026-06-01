<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags" %>

<html>
<head>
<title>Product List</title>
</head>
<body>

<h2>Product List</h2>

<table border="1" cellpadding="10">
    <tr>
        <th><spring:message code="product.id"/></th>
        <th><spring:message code="product.name"/></th>
        <th><spring:message code="product.price"/></th>
        <th><spring:message code="product.quantity"/></th>
    </tr>

    <c:forEach var="p" items="${products}">
        <tr>
            <td>${p.pid}</td>
            <td>${p.prodName}</td>
            <td>${p.price}</td>
            <td>${p.quantity}</td>
        </tr>
    </c:forEach>

</table>

</body>
</html>