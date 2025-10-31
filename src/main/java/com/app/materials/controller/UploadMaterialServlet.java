package com.app.materials.controller;

import com.app.materials.model.Material;
import com.app.materials.service.FileStorageUtil;
import com.app.materials.service.MaterialService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.UUID;

@WebServlet("/uploadMaterial")
@MultipartConfig(fileSizeThreshold=1024*1024, maxFileSize=1024*1024*5, maxRequestSize=1024*1024*10)
public class UploadMaterialServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MaterialService service = new MaterialService();
        String contextPath = getServletContext().getRealPath("");
        String uploadPath = FileStorageUtil.getUploadPath(contextPath);

        try {
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            String title = request.getParameter("title");
            Part filePart = request.getPart("studyFile");

            if (filePart == null || filePart.getSize() == 0 || title == null || title.trim().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/uploadForm?error=Missing title or file.");
                return;
            }

            String originalFileName = filePart.getSubmittedFileName();
            String fileExtension = originalFileName.substring(originalFileName.lastIndexOf("."));
            String uniqueFileName = UUID.randomUUID().toString() + fileExtension;
            String filePath = uploadPath + File.separator + uniqueFileName;
            filePart.write(filePath);

            Material material = new Material();
            material.setCourseId(courseId);
            material.setTitle(title.trim());
            material.setFileName(originalFileName);
            material.setUniqueFileName(uniqueFileName);
            material.setContentType(filePart.getContentType());
            material.setSize(filePart.getSize());
            material.setUploadDate(System.currentTimeMillis());

            MaterialService.addMaterial(material);
            response.sendRedirect(request.getContextPath() + "/materials?success=File uploaded successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/uploadForm?error=Server error during file save.");
        }
    }
}
