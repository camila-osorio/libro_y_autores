<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Agregar Libro</title>
    <link rel="stylesheet" href="/css/styles.css">
    </head>
<body>
    <h1>Agregar un nuevo libro</h1>
    <form action="/procesa/libro" method="post">
        <label for="nombreLibro">Nombre del libro:</label>
        <input type="text" id="nombreLibro" name="nombreLibro" required><br><br>

        <label for="nombreAutor">Autor:</label>
        <input type="text" id="nombreAutor" name="nombreAutor" required><br><br>

        <input type="submit" value="Guardar">
    </form>

    <p><a href="/libros">Volver a la lista de libros</a></p>
</body>
</html>