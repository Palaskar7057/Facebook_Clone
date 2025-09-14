package com.facebook;
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            Class.forName("org.postgresql.Driver");
            Connection con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/facebook", "postgres", "password");

            PreparedStatement ps = con.prepareStatement("SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            PrintWriter out = res.getWriter();
            res.setContentType("text/html");

            if (rs.next()) {
                out.println("<h2>Welcome " + rs.getString("username") + "!</h2>");
            } else {
                out.println("<h3>Login Failed</h3>");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
