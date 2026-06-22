<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <title>Nuevo Vehículo</title>
</head>
<body>

<h2>Añadir Vehículo</h2>

<form action="../VehiculoServlet" method="post">

    Matrícula: <input type="text" name="matricula"><br>
    Marca: <input type="text" name="marca"><br>
    Modelo: <input type="text" name="modelo"><br>
    Año: <input type="number" name="anio"><br>
    Combustible: <input type="text" name="combustible"><br>
    Kilometraje: <input type="number" name="kilometraje"><br>
    Estado: <input type="text" name="estado"><br>
    Fecha revisión: <input type="date" name="fechaRevision"><br>
    Conductor: <input type="text" name="conductor"><br>

    <input type="submit" value="Guardar">

</form>

</body>
</html>