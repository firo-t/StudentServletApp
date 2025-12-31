package com.example.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String yearStr = request.getParameter("year");

        if (name == null || email == null || yearStr == null ||
            name.isEmpty() || email.isEmpty() || yearStr.isEmpty()) {
            response.sendRedirect("index.jsp");
            return;
        }

        try {
            int year = Integer.parseInt(yearStr);

            Connection con = DBUtil.getConnection();
            String sql = "INSERT INTO students (name, email, year) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setInt(3, year);

            ps.executeUpdate();

            ps.close();
            con.close();

            response.sendRedirect("show_all");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
