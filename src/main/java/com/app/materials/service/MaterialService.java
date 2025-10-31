package com.app.materials.service;

import com.app.materials.model.Course;
import com.app.materials.model.Material;
import java.util.*;
import java.util.stream.Collectors;

public class MaterialService {
    private static final List<Course> COURSE_DB = new ArrayList<>();
    private static final List<Material> MATERIAL_DB = new ArrayList<>();
    private static int MATERIAL_ID_COUNTER = 1;

    static {
        COURSE_DB.add(new Course(101, "CS201", "Data Structures", "Dr. Elena Rossi", "Fall 2024"));
        COURSE_DB.add(new Course(202, "MA101", "Calculus I", "Prof. John Smith", "Fall 2024"));
        COURSE_DB.add(new Course(303, "HI305", "Modern History", "Dr. Anya Sharma", "Spring 2024"));

        Material m1 = new Material();
        m1.setId(MATERIAL_ID_COUNTER++);
        m1.setCourseId(101);
        m1.setTitle("Linked List Lecture Slides");
        m1.setFileName("CS201_Lec03.pdf");
        m1.setUniqueFileName("abc-12345.pdf");
        m1.setContentType("application/pdf");
        m1.setSize(204800);
        m1.setUploadDate(System.currentTimeMillis() - 86400000);
        MATERIAL_DB.add(m1);

        Material m2 = new Material();
        m2.setId(MATERIAL_ID_COUNTER++);
        m2.setCourseId(202);
        m2.setTitle("Derivative Practice Set");
        m2.setFileName("CalcI_WS05.docx");
        m2.setUniqueFileName("def-67890.docx");
        m2.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
        m2.setSize(102400);
        m2.setUploadDate(System.currentTimeMillis());
        MATERIAL_DB.add(m2);
    }

    public List<Course> getAllCourses() { return COURSE_DB; }

    public List<Material> getAllMaterials() {
        return MATERIAL_DB.stream()
            .sorted(Comparator.comparing(Material::getUploadDate).reversed())
            .collect(Collectors.toList());
    }

    public Optional<Material> getMaterialById(int id) {
        return MATERIAL_DB.stream().filter(m -> m.getId() == id).findFirst();
    }

    public static void addMaterial(Material material) {
        material.setId(MATERIAL_ID_COUNTER++);
        MATERIAL_DB.add(material);
    }

    public Optional<Course> getCourseById(int id) {
        return COURSE_DB.stream().filter(c -> c.getId() == id).findFirst();
    }
}
