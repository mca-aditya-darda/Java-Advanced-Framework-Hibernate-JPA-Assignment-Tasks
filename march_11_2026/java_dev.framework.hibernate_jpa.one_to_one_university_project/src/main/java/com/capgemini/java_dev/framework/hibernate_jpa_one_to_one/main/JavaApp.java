package com.capgemini.java_dev.framework.hibernate_jpa_one_to_one.main;

import java.util.Scanner;
import jakarta.persistence.*;
import com.capgemini.java_dev.framework.hibernate_jpa_one_to_one.entity.*;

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

			int choice;

			try {
				choice = Integer.parseInt(sc.nextLine());
			} catch (Exception e) {
				System.out.println("Invalid input. Enter numbers only.");
				continue;
			}

			switch (choice) {

			case 1: {

				EntityTransaction et = em.getTransaction();

				try {

					et.begin();

					University u = new University();
					College c = new College();
					Department d = new Department();
					Student s = new Student();
					Project p = new Project();

					System.out.print("University ID: ");
					u.setId(Integer.parseInt(sc.nextLine()));

					System.out.print("University Name: ");
					u.setName(sc.nextLine());

					System.out.print("College ID: ");
					c.setId(Integer.parseInt(sc.nextLine()));

					System.out.print("College Name: ");
					c.setName(sc.nextLine());

					System.out.print("Department ID: ");
					d.setId(Integer.parseInt(sc.nextLine()));

					System.out.print("Department Name: ");
					d.setName(sc.nextLine());

					System.out.print("Student ID: ");
					s.setId(Integer.parseInt(sc.nextLine()));

					System.out.print("Student Name: ");
					s.setName(sc.nextLine());

					System.out.print("Mail ID: ");
					s.setMailId(sc.nextLine());

					System.out.print("Contact Number: ");
					s.setContactNumber(Long.parseLong(sc.nextLine()));

					System.out.print("Project ID: ");
					p.setId(Integer.parseInt(sc.nextLine()));

					System.out.print("Project Name: ");
					p.setName(sc.nextLine());

					System.out.print("Project Description: ");
					p.setDescription(sc.nextLine());

					s.setProject(p);
					d.setStudent(s);
					c.setDepartment(d);
					u.setCollege(c);

					em.persist(u);

					et.commit();

					System.out.println("Inserted Successfully");

				} catch (Exception e) {

					if (et.isActive())
						et.rollback();

					System.out.println("Insertion Failed");
				}

				break;
			}

			case 2: {

				System.out.print("Enter University ID: ");
				int id = Integer.parseInt(sc.nextLine());

				University u = em.find(University.class, id);

				if (u == null) {
					System.out.println("University Not Found");
					break;
				}

				College c = u.getCollege();
				Department d = c.getDepartment();
				Student s = d.getStudent();
				Project p = s.getProject();

				System.out.println("\n===== DATA =====");

				System.out.println("University ID : " + u.getId());
				System.out.println("University Name : " + u.getName());

				System.out.println("College ID : " + c.getId());
				System.out.println("College Name : " + c.getName());

				System.out.println("Department ID : " + d.getId());
				System.out.println("Department Name : " + d.getName());

				System.out.println("Student ID : " + s.getId());
				System.out.println("Student Name : " + s.getName());

				System.out.println("Project ID : " + p.getId());
				System.out.println("Project Name : " + p.getName());

				break;
			}

			case 3: {

				EntityTransaction et = em.getTransaction();

				try {

					et.begin();

					System.out.print("Enter University ID: ");
					int id = Integer.parseInt(sc.nextLine());

					University u = em.find(University.class, id);

					if (u == null) {
						System.out.println("University Not Found");
						et.rollback();
						break;
					}

					System.out.print("Enter New University Name: ");
					u.setName(sc.nextLine());

					et.commit();

					System.out.println("Updated Successfully");

				} catch (Exception e) {

					if (et.isActive())
						et.rollback();

					System.out.println("Update Failed");
				}

				break;
			}

			case 4: {

				EntityTransaction et = em.getTransaction();

				try {

					et.begin();

					System.out.print("Enter University ID: ");
					int id = Integer.parseInt(sc.nextLine());

					University u = em.find(University.class, id);

					if (u == null) {
						System.out.println("University Not Found");
						et.rollback();
						break;
					}

					em.remove(u);

					et.commit();

					System.out.println("Deleted Successfully");

				} catch (Exception e) {

					if (et.isActive())
						et.rollback();

					System.out.println("Delete Failed");
				}

				break;
			}

			case 5: {

				em.close();
				emf.close();
				sc.close();

				System.out.println("Resources Closed");
				System.exit(0);
			}

			default:
				System.out.println("Invalid Choice");
			}
		}
	}

}
