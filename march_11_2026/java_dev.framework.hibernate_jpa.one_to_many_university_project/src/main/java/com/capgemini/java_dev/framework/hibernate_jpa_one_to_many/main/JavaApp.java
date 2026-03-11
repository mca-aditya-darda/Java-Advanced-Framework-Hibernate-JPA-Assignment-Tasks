package com.capgemini.java_dev.framework.hibernate_jpa_one_to_many.main;

import jakarta.persistence.*;
import java.util.*;

import com.capgemini.java_dev.framework.hibernate_jpa_one_to_many.entity.*;

public class JavaApp {

    public static void execute() {

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpa");
        EntityManager em = emf.createEntityManager();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 Insert");
            System.out.println("2 Read");
            System.out.println("3 Update");
            System.out.println("4 Delete");
            System.out.println("5 Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            EntityTransaction et = em.getTransaction();

            try {

                switch (choice) {

                    // ================= INSERT =================
                    case 1:

                        et.begin();

                        System.out.print("Enter University ID: ");
                        int uId = sc.nextInt();

                        System.out.print("Enter University Name: ");
                        String uName = sc.next();

                        System.out.print("Enter number of Colleges: ");
                        int collegeCount = sc.nextInt();

                        List<College> collegeList = new ArrayList<>();

                        for (int i = 0; i < collegeCount; i++) {

                            System.out.println("\nCollege " + (i + 1));

                            System.out.print("College ID: ");
                            int cId = sc.nextInt();

                            System.out.print("College Name: ");
                            String cName = sc.next();

                            System.out.print("Enter number of Departments: ");
                            int deptCount = sc.nextInt();

                            List<Department> deptList = new ArrayList<>();

                            for (int j = 0; j < deptCount; j++) {

                                System.out.println("\nDepartment " + (j + 1));

                                System.out.print("Department ID: ");
                                int dId = sc.nextInt();

                                System.out.print("Department Name: ");
                                String dName = sc.next();

                                System.out.print("Enter number of Students: ");
                                int studentCount = sc.nextInt();

                                List<Student> studentList = new ArrayList<>();

                                for (int k = 0; k < studentCount; k++) {

                                    System.out.println("\nStudent " + (k + 1));

                                    System.out.print("Student ID: ");
                                    int sId = sc.nextInt();

                                    System.out.print("Student Name: ");
                                    String sName = sc.next();

                                    System.out.print("Mail ID: ");
                                    String mail = sc.next();

                                    System.out.print("Contact Number: ");
                                    long contact = sc.nextLong();

                                    System.out.print("Enter number of Projects: ");
                                    int projectCount = sc.nextInt();

                                    List<Project> projectList = new ArrayList<>();

                                    for (int m = 0; m < projectCount; m++) {

                                        System.out.println("\nProject " + (m + 1));

                                        System.out.print("Project ID: ");
                                        int pId = sc.nextInt();

                                        System.out.print("Project Name: ");
                                        String pName = sc.next();

                                        System.out.print("Project Description: ");
                                        String pDesc = sc.next();

                                        projectList.add(new Project(pId, pName, pDesc));
                                    }

                                    studentList.add(
                                            new Student(sId, sName, mail, contact, projectList)
                                    );
                                }

                                deptList.add(
                                        new Department(dId, dName, studentList)
                                );
                            }

                            collegeList.add(
                                    new College(cId, cName, deptList)
                            );
                        }

                        University university = new University(uId, uName, collegeList);

                        em.persist(university);

                        et.commit();

                        System.out.println("Inserted Successfully");

                        break;

                    // ================= READ =================
                    case 2:

                        System.out.print("Enter University ID: ");
                        int readId = sc.nextInt();

                        University u = em.find(University.class, readId);

                        if (u == null) {
                            System.out.println("University Not Found");
                            break;
                        }

                        System.out.println("University: " + u.getName());

                        for (College c : u.getColleges()) {

                            System.out.println(" College: " + c.getName());

                            for (Department d : c.getDepartments()) {

                                System.out.println("  Department: " + d.getName());

                                for (Student s : d.getStudents()) {

                                    System.out.println("   Student: " + s.getName());

                                    for (Project p : s.getProjects()) {

                                        System.out.println("    Project: " + p.getName());
                                    }
                                }
                            }
                        }

                        break;

                    // ================= UPDATE =================
                    case 3:

                        et.begin();

                        System.out.print("Enter University ID: ");
                        int updateId = sc.nextInt();

                        University updateUni = em.find(University.class, updateId);

                        if (updateUni == null) {
                            System.out.println("University Not Found");
                            break;
                        }

                        System.out.print("Enter New University Name: ");
                        updateUni.setName(sc.next());

                        et.commit();

                        System.out.println("Updated Successfully");

                        break;

                    // ================= DELETE =================
                    case 4:

                        et.begin();

                        System.out.print("Enter University ID: ");
                        int deleteId = sc.nextInt();

                        University deleteUni = em.find(University.class, deleteId);

                        if (deleteUni == null) {
                            System.out.println("University Not Found");
                            break;
                        }

                        em.remove(deleteUni);

                        et.commit();

                        System.out.println("Deleted Successfully");

                        break;

                    // ================= EXIT =================
                    case 5:

                        em.close();
                        emf.close();
                        sc.close();

                        System.out.println("Resources Closed");
                        System.exit(0);

                    default:
                        System.out.println("Invalid Choice");
                }

            } catch (Exception e) {

                if (et.isActive())
                    et.rollback();

                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}