package com.app.materials.controller;

import com.app.materials.model.Material;
import com.app.materials.service.FileStorageUtil;
import com.app.materials.service.MaterialService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.Optional;

@WebServlet("/download")
public class DownloadMaterialServlet extends HttpServlet {
    private MaterialService service = new MaterialService();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String materialIdStr = request.getParameter("id");
        if (materialIdStr == null) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing Material ID.");
            return;
        }

        try {
            int materialId = Integer.parseInt(materialIdStr);
            Optional<Material> materialOpt = service.getMaterialById(materialId);
            if (!materialOpt.isPresent()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Material not found.");
                return;
            }

            Material material = materialOpt.get();
            String contextPath = getServletContext().getRealPath("");
            String uploadPath = FileStorageUtil.getUploadPath(contextPath);
            File downloadFile = new File(uploadPath + File.separator + material.getUniqueFileName());
            if (!downloadFile.exists()) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "File not found.");
                return;
            }

            response.setContentType(material.getContentType());
            response.setContentLength((int) downloadFile.length());
            response.setHeader("Content-Disposition", "attachment; filename=\"" + material.getFileName() + "\"");

            try (FileInputStream inputStream = new FileInputStream(downloadFile);
                 OutputStream outputStream = response.getOutputStream()) {
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    outputStream.write(buffer, 0, bytesRead);
                }
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Material ID format.");
        }
    }
}
