package com.db;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/TestingClass1")
public class TestingClass1 extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/std_details?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
                "root","swathi@123"
            );

            out.println("<h2>✅ Database Connected Successfully</h2>");
            System.out.println("DATABASE CONNECTION SUCCESSFUL");

            con.close();

        } catch (Exception e) {
            out.println("<h2>❌ Database Connection Failed</h2>");
            e.printStackTrace();
        }
    }
}
