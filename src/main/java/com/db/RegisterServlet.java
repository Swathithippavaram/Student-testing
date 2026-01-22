package com.db;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // 1. Read form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String branch = request.getParameter("branch");

        try {
            // 2. Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3. Create connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/std_details?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
                "root",
                "swathi@123"
            );

            // 4. SQL insert query
            String sql = "INSERT INTO registration(name, email, branch) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, branch);

            // 5. Execute query
            ps.executeUpdate();

            out.println("<h2>✅ Registration Successful</h2>");

            con.close();

        } catch (Exception e) {
            out.println("<h2>❌ Registration Failed</h2>");
            e.printStackTrace();
        }
    }
}
