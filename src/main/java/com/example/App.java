package com.example;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.example.entity.Student;
import com.example.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while(true) {

            System.out.println("\n===== Student Management =====");
            System.out.println("1. Insert Student");
            System.out.println("2. View Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch(choice) {

            case 1:

                Session session1 = HibernateUtil.getSessionFactory().openSession();
                Transaction tx1 = session1.beginTransaction();

                System.out.print("Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Course: ");
                String course = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();

                Student s = new Student(id,name,email,course,age);

                session1.save(s);

                tx1.commit();
                session1.close();

                System.out.println("Student inserted successfully.");
                break;

            case 2:

                Session session2 = HibernateUtil.getSessionFactory().openSession();

                System.out.print("Enter Student ID: ");
                int sid = sc.nextInt();

                Student st = session2.get(Student.class, sid);

                if(st != null) {

                    System.out.println("ID : " + st.getStudentId());
                    System.out.println("Name : " + st.getStudentName());
                    System.out.println("Email : " + st.getEmail());
                    System.out.println("Course : " + st.getCourse());
                    System.out.println("Age : " + st.getAge());

                } else {

                    System.out.println("Student not found.");

                }

                session2.close();
                break;

            case 3:

                Session session3 = HibernateUtil.getSessionFactory().openSession();
                Transaction tx3 = session3.beginTransaction();

                System.out.print("Enter Student ID: ");
                int uid = sc.nextInt();

                Student update = session3.get(Student.class, uid);

                if(update != null) {

                    sc.nextLine();

                    System.out.print("New Course: ");
                    update.setCourse(sc.nextLine());

                    System.out.print("New Age: ");
                    update.setAge(sc.nextInt());

                    session3.update(update);

                    System.out.println("Student Updated Successfully.");

                } else {

                    System.out.println("Student not found.");

                }

                tx3.commit();
                session3.close();

                break;

            case 4:

                Session session4 = HibernateUtil.getSessionFactory().openSession();
                Transaction tx4 = session4.beginTransaction();

                System.out.print("Enter Student ID: ");
                int did = sc.nextInt();

                Student delete = session4.get(Student.class, did);

                if(delete != null) {

                    session4.delete(delete);

                    System.out.println("Student Deleted Successfully.");

                } else {

                    System.out.println("Student not found.");

                }

                tx4.commit();
                session4.close();

                break;

            case 5:

                HibernateUtil.getSessionFactory().close();
                sc.close();
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }
        }
    }
}