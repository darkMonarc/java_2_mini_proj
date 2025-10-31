package com.app.materials.model;

/**
 * Represents a Course for categorization.
 */
public class Course {
    private int id;
    private String code;
    private String name;
    private String professor;
    private String semester;

    public Course(int id, String code, String name, String professor, String semester) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.professor = professor;
        this.semester = semester;
    }

    public int getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getProfessor() { return professor; }
    public String getSemester() { return semester; }
}
