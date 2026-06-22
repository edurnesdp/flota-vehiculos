
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="model.Vehiculo" %>

<%
    Vehiculo v = (Vehiculo) request.getAttribute("vehiculo");
%>

<html>
<head>
    <title>Editar Vehículo</title>
</head>
<body>

<h2>Editar Vehículo</h2>

../VehiculoServlet

    <input type="hidden" name="accion" value="actualizar">

    Matrícula: <input type="text" name="matricula" value="<%= v.getMatricula() %>" readonly><br>

    Marca: <input type="text" name="marca" value="<%= v.getMarca() %>"><br>

    Modelo: <input type="text" name="modelo" value="<%= v.getModelo() %>"><br>

    Año: <input type="number" name="anio" value="<%= v.getAnio() %>"><br>

    Combustible: <input type="text" name="combustible" value="<%= v.getCombustible() %>"><br>

    Kilometraje: <input type="number" name="kilometraje" value="<%= v.getKilometraje() %>"><br>

    Estado: <input type="text" name="estado" value="<%= v.getEstado() %>"><br>

    Fecha revisión: <input type="date" name="fechaRevision" value="<%= v.getFechaRevision() %>"><br>

    Conductor: <input type="text" name="conductor" value="<%= v.getConductor() %>"><br>

    <input type="submit" value="Actualizar">

</form>

</body>
</html>
