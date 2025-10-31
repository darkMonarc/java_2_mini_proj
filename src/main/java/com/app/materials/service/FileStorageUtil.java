package com.app.materials.service;

import java.io.File;

public class FileStorageUtil {
    private static final String UPLOAD_DIRECTORY = "uploaded_materials_repo";

    public static String getUploadPath(String servletContextPath) {
        String uploadPath = servletContextPath + File.separator + UPLOAD_DIRECTORY;
        File uploadDir = new File(uploadPath);

        if (!uploadDir.exists()) {
            if (uploadDir.mkdirs()) {
                System.out.println("Created upload directory: " + uploadPath);
            } else {
                System.err.println("ERROR: Could not create upload directory: " + uploadPath);
            }
        }
        return uploadPath;
    }
}
