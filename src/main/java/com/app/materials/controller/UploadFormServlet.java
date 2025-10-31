package com.app.materials.controller;

import com.app.materials.model.Course;
import com.app.materials.service.MaterialService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/uploadForm")
public class UploadFormServlet extends HttpServlet {
    private MaterialService service = new MaterialService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Course> courseList = service.getAllCourses();
        request.setAttribute("courseList", courseList);
        request.getRequestDispatcher("/upload_form.jsp").forward(request, response);
    }
}
