package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "SvUsuario", urlPatterns = {"/SvUsuario"})
public class SvUsuario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // 1. Recibimos los datos del formulario
        String nombre = request.getParameter("nombre");
        String correo = request.getParameter("correo");

        // 2. Guardamos los datos para el JSP
        request.setAttribute("nom", nombre);
        request.setAttribute("ema", correo);

        // 3. Saltamos a la página de respuesta
        request.getRequestDispatcher("respuesta.jsp").forward(request, response);
    }
}