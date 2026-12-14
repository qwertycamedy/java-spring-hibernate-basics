package com.qwertycamedy.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "groups")
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "group_number", nullable = false, length = 10)
    private String groupNumber;

    @Column(name = "faculty_type", nullable = false)
    private FacultyType facultyType;

    @OneToMany(mappedBy = "group", cascade = CascadeType.ALL)
    private List<Student> students;

    public Group() {

    }

    public Group(String groupNumber, FacultyType facultyType) {
        this.groupNumber = groupNumber;
        this.facultyType = facultyType;
    }

    public void addStudentToGroup(Student student) {
        if (students == null) {
            students = new ArrayList<>();
        }

        students.add(student);

        student.setGroup(this);
    }

    public int getId() {
        return id;
    }

    public String getGroupNumber() {
        return groupNumber;
    }

    public FacultyType getFacultyType() {
        return facultyType;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setGroupNumber(String groupNumber) {
        this.groupNumber = groupNumber;
    }

    public void setFacultyType(FacultyType facultyType) {
        this.facultyType = facultyType;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Group{" +
                "\n id=" + id +
                "\n groupNumber=" + groupNumber +
                "\n facultyType=" + facultyType +
                "\n}";
    }
}
