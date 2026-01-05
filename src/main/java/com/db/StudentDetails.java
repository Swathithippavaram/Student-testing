package com.db;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentDetails")
public class StudentDetails extends HttpServlet {

    // ✅ CORRECT use of @Override (HttpServlet method)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String idStr = request.getParameter("id");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String branch = request.getParameter("branch");

        // Validation
        if (idStr == null || idStr.trim().isEmpty() ||
            name == null || name.trim().isEmpty() ||
            email == null || email.trim().isEmpty() ||
            branch == null || branch.trim().isEmpty()) {

            out.print("❌ All fields are mandatory");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            out.print("❌ ID must be a number");
            return;
        }

        Map<Integer, Student1> stdmap = new HashMap<>();
        Student1 std = new Student1(id, name, email, branch);
        stdmap.put(id, std);

        out.print("✅ Data added successfully<br><br>");
        out.print("Student Details:<br>");
        out.print("ID: " + std.getId() + "<br>");
        out.print("Name: " + std.getName() + "<br>");
        out.print("Email: " + std.getEmail() + "<br>");
        out.print("Branch: " + std.getBranch());
    }
}
