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

            // Section basketball = new Section(SectionType.BASKETBALL);
            // Section football = new Section(SectionType.FOOTBALL);
            // Section voleyball = new Section(SectionType.VOLEYBALL);

            // entityManager.persist(basketball);
            // entityManager.persist(football);
            // entityManager.persist(voleyball);

            // Student student1 = new Student(21, "student1", "student1", "student1@mail.ru");
            // Student student2 = new Student(21, "student2", "student2", "student2@mail.ru");
            // Student student3 = new Student(21, "student3", "student3", "student3@mail.ru");

            // student1.setSections(Arrays.asList(basketball, football));
            // student2.setSections(Arrays.asList(basketball));
            // student3.setSections(Arrays.asList(voleyball));

            // entityManager.persist(student1);
            // entityManager.persist(student2);
            // entityManager.persist(student3);

            // Student student = entityManager.find(Student.class, 25);
            // System.out.println(student);
            // System.out.println(student.getSections());

            // Section section = entityManager.find(Section.class, 1);
            // section.setStudents(Collections.emptyList());
            // entityManager.merge(section);

            Section section = entityManager.find(Section.class, 2);
            section.setStudents(Collections.emptyList());
            entityManager.merge(section);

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
