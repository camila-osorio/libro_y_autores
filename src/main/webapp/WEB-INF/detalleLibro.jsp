<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Detalle del Libro</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <c:choose>
        <c:when test="${not empty nombreLibro}">
            <h1>${nombreLibro}</h1>
            <p><strong>Autor:</strong> ${nombreAutor}</p>
        </c:when>
        <c:otherwise>
            <h2 class = "message">${mensaje}</h2>
        </c:otherwise>
    </c:choose>

    <p><a href="/libros">Volver a la lista de libros</a></p>
</body>
</html>