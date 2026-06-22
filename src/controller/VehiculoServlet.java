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
    
    
    if (accion != null && accion.equals("actualizar")) {

        Vehiculo v = new Vehiculo();
        String matricula = request.getParameter("matricula");
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");
        int anio = Integer.parseInt(request.getParameter("anio"));
        String combustible = request.getParameter("combustible");
        int kilometraje = Integer.parseInt(request.getParameter("kilometraje"));
        String estado = request.getParameter("estado");
        String fechaRevision = request.getParameter("fechaRevision");
        String conductor = request.getParameter("conductor");
   
        v.setMatricula(matricula);
    v.setMarca(marca);
    v.setModelo(modelo);
    v.setAnio(anio);
    v.setCombustible(combustible);
    v.setKilometraje(kilometraje);  
    v.setEstado(estado);    
    v.setFechaRevision(fechaRevision);
    v.setConductor(conductor);
    dao.actualizar(v);


        } else     {

    String matricula = request.getParameter("matricula");
    String marca = request.getParameter("marca");
    String modelo = request.getParameter("modelo");
    int anio = Integer.parseInt(request.getParameter("anio"));
    String combustible = request.getParameter("combustible");
    int kilometraje = Integer.parseInt(request.getParameter("kilometraje"));
    String estado = request.getParameter("estado");
    String fechaRevision = request.getParameter("fechaRevision");
    String conductor = request.getParameter("conductor");
    Vehiculo v = new Vehiculo();
    v.setMatricula(matricula);
    v.setMarca(marca);
    v.setModelo(modelo);
    v.setAnio(anio);
    v.setCombustible(combustible);
    v.setKilometraje(kilometraje);  
    v.setEstado(estado);    
    v.setFechaRevision(fechaRevision);
    v.setConductor(conductor);

    dao.insertar(v);

    response.sendRedirect("VehiculoServlet");

    }
    

}



}