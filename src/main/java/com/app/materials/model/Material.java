package com.app.materials.model;

/**
 * Represents a piece of study material (file metadata).
 */
public class Material {
    private int id;
    private int courseId;
    private String title;
    private String fileName;
    private String uniqueFileName;
    private String contentType;
    private long size;
    private long uploadDate;

    public Material() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getUniqueFileName() { return uniqueFileName; }
    public void setUniqueFileName(String uniqueFileName) { this.uniqueFileName = uniqueFileName; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public long getUploadDate() { return uploadDate; }
    public void setUploadDate(long uploadDate) { this.uploadDate = uploadDate; }
}
