package org.example.studentregistrationform;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/register")
public class StudentServlet extends HttpServlet {

    List<StudentModel> studentList = new ArrayList<>();

    public void doPost(HttpServletRequest request, HttpServletResponse response
    ) throws IOException, ServletException {

        String name = request.getParameter("name");
        String rollno = request.getParameter("rollno");
        String course = request.getParameter("course");

        StudentModel student = new StudentModel(name, rollno, course);

        studentList.add(student);

        request.setAttribute("studentList", studentList);

        RequestDispatcher rd = request.getRequestDispatcher("display.jsp");
        rd.forward(request, response);
    }
}