package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import dao.VehiculoDAO;
import model.Vehiculo;

@WebServlet("/VehiculoServlet")
public class VehiculoServlet extends HttpServlet {

    VehiculoDAO dao = new VehiculoDAO();


protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

           
    String accion = request.getParameter("accion");

    if (accion == null) {

        List<Vehiculo> lista = dao.listar();
        request.setAttribute("vehiculos", lista);
        request.getRequestDispatcher("views/lista.jsp").forward(request, response);

    } else if (accion.equals("eliminar")) {

        String matricula = request.getParameter("matricula");
        dao.eliminar(matricula);

        response.sendRedirect("VehiculoServlet");
    } else if (accion.equals("editar")) {
        String matricula = request.getParameter("matricula");
        Vehiculo v = dao.obtenerPorMatricula(matricula);
        request.setAttribute("vehiculo", v);
        request.getRequestDispatcher("views/editar.jsp").forward(request, response);
    }
}





protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    String accion = request.getParameter("accion");
    
    Vehiculo v = new Vehiculo();
    v.setMatricula(request.getParameter("matricula"));
    v.setMarca(request.getParameter("marca"));
    v.setModelo(request.getParameter("modelo"));
    v.setAnio(Integer.parseInt(request.getParameter("anio")));
    v.setCombustible(request.getParameter("combustible"));
    v.setKilometraje(Integer.parseInt(request.getParameter("kilometraje")));  
    v.setEstado(request.getParameter("estado"));    
    v.setFechaRevision(request.getParameter("fechaRevision"));
    v.setConductor(request.getParameter("conductor"));
    
    if (accion != null && accion.equals("actualizar")) {
        dao.actualizar(v);
    } else {
        dao.insertar(v);

    response.sendRedirect("VehiculoServlet");

    }
    

}



}