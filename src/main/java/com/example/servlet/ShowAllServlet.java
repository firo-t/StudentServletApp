package com.example.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/show_all")
public class ShowAllServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<String[]> students = new ArrayList<>();

        try {
            Connection con = DBUtil.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                    "SELECT name, email, year FROM students");

            while (rs.next()) {
                students.add(new String[] {
                        rs.getString("name"),
                        rs.getString("email"),
                        String.valueOf(rs.getInt("year"))
                });
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            throw new ServletException(e);
        }

        request.setAttribute("students", students);
        request.getRequestDispatcher("show.jsp")
               .forward(request, response);
    }
}
