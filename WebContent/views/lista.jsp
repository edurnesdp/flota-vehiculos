<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Vehiculo" %>

<html>
<head>
    <title>Lista de Vehículos</title>
</head>
<body>

<h2>Lista de Vehículos</h2>

<table border="1">
    <tr>
        <th>Matrícula</th>
        <th>Marca</th>
        <th>Modelo</th>
    </tr>

<%
    List<Vehiculo> lista = (List<Vehiculo>) request.getAttribute("vehiculos");

    if (lista != null) {
        for (Vehiculo v : lista) {
%>
    <tr>
        <td><%= v.getMatricula() %></td>
        <td><%= v.getMarca() %></td>
        <td><%= v.getModelo() %></td>
    </tr>
<%
        }
    }
%>

</table>

</body>
</html>
