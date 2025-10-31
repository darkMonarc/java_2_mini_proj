package com.app.materials.controller;

import com.app.materials.model.Material;
import com.app.materials.service.MaterialService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/materials")
public class ListMaterialsServlet extends HttpServlet {
    private MaterialService service = new MaterialService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Material> materialList = service.getAllMaterials();
        request.setAttribute("materialList", materialList);
        request.setAttribute("materialService", service);
        request.getRequestDispatcher("/materials.jsp").forward(request, response);
    }
}
