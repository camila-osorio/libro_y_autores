<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Lista de Libros</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <h1>Libros disponibles</h1>
    <ul>
        <c:forEach var="libro" items="${libros}">
            <li>
                <a href="/libros/${libro}">${libro}</a>
            </li>
        </c:forEach>
    </ul>

    <p><a href="/libros/formulario">Agregar nuevo libro</a></p>
</body>
</html>