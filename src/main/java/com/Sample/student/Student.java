package com.Sample.student;

public class Student {
    private Integer id;
    private String name;
    private Character section;
    private Byte classStudying;

    public Student() {
    }

    public Student(Integer id, String name, Character sec, Byte classStudying){
        this.id = id;
        this.name = name;
        this.section = sec;
        this.classStudying = classStudying;
    }

    // 3. MANDATORY: Getters and Setters so Spring can access private fields
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Character getSection() { return section; }
    public void setSection(Character section) { this.section = section; }

    public Byte getClassStudying() { return classStudying; }
    public void setClassStudying(Byte classStudying) { this.classStudying = classStudying; }
}
