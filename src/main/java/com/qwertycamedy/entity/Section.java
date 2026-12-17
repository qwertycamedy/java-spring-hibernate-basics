package com.qwertycamedy.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sections")
public class Section {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "section_type", nullable = false)
    private SectionType sectionType;

    @ManyToMany
    @JoinTable(name = "students_sections", joinColumns = @JoinColumn(name = "section_id"), inverseJoinColumns = @JoinColumn(name = "student_id"))
    private List<Student> students;

    public Section() {

    }

    public Section(SectionType sectionType) {
        this.sectionType = sectionType;
    }

    public int getId() {
        return id;
    }

    public SectionType getSectionType() {
        return sectionType;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setSectionType(SectionType sectionType) {
        this.sectionType = sectionType;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Section{" +
                "\n id=" + id +
                "\n sectionType=" + sectionType +
                "\n}";
    }
}
