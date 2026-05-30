package controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegistroUsuarioServlet")
public class RegistroUsuarioServlet extends HttpServlet {

    // Configuración de la base de datos 
    private static final String URL = "jdbc:mysql://localhost:3306/bd_babelduo";
    private static final String USER = "root"; // Usuario por defecto de phpMyAdmin
    private static final String PASSWORD = ""; 

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String first_name = request.getParameter("firstname");
        String last_name = request.getParameter("lastname");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword  = request.getParameter("confirmPassword");

        // Verificar que las contraseñas coincidan
        if (!password.equals(confirmPassword)) {

            response.sendRedirect("index.html?register=passworderror");
        
            return;
        }

        Connection conn = null;
        PreparedStatement ps = null;
       

        try {
            // Registrar el driver de MySQL
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);

            // Consulta SQL 
            String sql = "INSERT INTO users(first_name,last_name,email,password,language_id) VALUES(?,?,?,?,?)";
            ps = conn.prepareStatement(sql);
            ps.setString(1, first_name);
            ps.setString(2, last_name);
            ps.setString(3, email);
            ps.setString(4, password);
            ps.setInt(5, 2); // Inglés por defecto


            int filas = ps.executeUpdate();

            if (filas > 0) {

                response.sendRedirect("index.html?register=success");
            
            } else {
            
                response.sendRedirect("index.html?register=error");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        } finally {
            // Cerrar recursos de forma segura
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}