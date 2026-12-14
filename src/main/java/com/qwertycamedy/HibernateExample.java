package com.qwertycamedy;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.qwertycamedy.config.HibernateConfig;
import com.qwertycamedy.entity.Address;
import com.qwertycamedy.entity.FacultyType;
import com.qwertycamedy.entity.Group;
import com.qwertycamedy.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class HibernateExample {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);
        EntityManagerFactory entityManagerFactory = context.getBean(EntityManagerFactory.class);
        EntityManager entityManager = entityManagerFactory.createEntityManager();

        try {
            entityManager.getTransaction().begin();

            Group group = entityManager.find(Group.class, 7);
            entityManager.remove(group);
            // Group group = new Group("2343", FacultyType.IT);
            // Student student1 = new Student(20, "A1", "B", "C", "abc1@ma.co");
            // Student student2 = new Student(20, "A2", "B", "C", "abc2@ma.co");
            // Student student3 = new Student(20, "A3", "B", "C", "abc3@ma.co");

            // group.addStudentToGroup(student1);
            // group.addStudentToGroup(student2);
            // group.addStudentToGroup(student3);

            // entityManager.persist(group);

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
