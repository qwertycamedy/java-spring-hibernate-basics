package com.qwertycamedy;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qwertycamedy.config.HibernateConfig;
import com.qwertycamedy.entity.Address;
import com.qwertycamedy.entity.FacultyType;
import com.qwertycamedy.entity.Group;
import com.qwertycamedy.entity.Section;
import com.qwertycamedy.entity.SectionType;
import com.qwertycamedy.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;

public class HibernateExample {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        EntityManagerFactory entityManagerFactory = context.getBean(EntityManagerFactory.class);
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            // Student student1 = new Student(21, "Iliyas", "Kai", "kai@ma.ro");

            // Address address1 = new Address("Altynsarina", 6, 2);
            // student1.setAddress(address1);

            // Group group1 = new Group("2011", FacultyType.CHEMISTRY);
            // group1.addStudentToGroup(student1);

            // Student student2 = new Student(21, "Sabr", "Dum", "sab@ma.ro");

            // Address address2 = new Address("Abaya", 1, 12);
            // student2.setAddress(address2);

            // Group group2 = new Group("2009", FacultyType.IT);
            // group2.addStudentToGroup(student2);

            // Section section = new Section(SectionType.BASKETBALL);
            // section.setStudents(Arrays.asList(student1, student2));

            // entityManager.persist(student1);
            // entityManager.persist(student2);
            // entityManager.persist(address1);
            // entityManager.persist(address2);
            // entityManager.persist(group1);
            // entityManager.persist(group2);
            // entityManager.persist(section);

            // Section section = entityManager.find(Section.class, 4);
            // System.out.println(section);

            // List<Student> students = section.getStudents();

            // for (Student student : students) {
            //     System.out.println(student);
            // }

            Student student = entityManager.find(Student.class, 13);
            System.out.println(student);
            System.out.println(student.getAddress());
            System.out.println(student.getGroup());

            entityManager.getTransaction().commit();
        } catch (Exception error) {
            System.out.println("Exception caught, executing rollback... \n Error: " + error);
            entityManager.getTransaction().rollback();
        } finally {
            entityManager.close();
        }

        context.close();
    }
}
