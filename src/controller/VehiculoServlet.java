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

            List<Vehiculo> lista = dao.listar();
            request.setAttribute("vehiculos", lista);
            RequestDispatcher dispatcher = request.getRequestDispatcher("vehiculos.jsp");
            dispatcher.forward(request, response);

}


}