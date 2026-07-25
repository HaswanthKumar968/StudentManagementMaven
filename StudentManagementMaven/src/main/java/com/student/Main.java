package com.student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n=======================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("=======================================");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("\nEnter Your Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                System.out.print("Enter ID : ");
                int id = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Name : ");
                String name = sc.nextLine();

                System.out.print("Enter Age : ");
                int age = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter Course : ");
                String course = sc.nextLine();

                Student s = new Student(id, name, age, course);

                dao.addStudent(s);

                break;

            case 2:

                dao.viewStudents();

                break;

            case 3:

                System.out.print("Enter Student ID : ");
                int uid = sc.nextInt();

                sc.nextLine();

                System.out.print("Enter New Course : ");
                String newCourse = sc.nextLine();

                dao.updateStudent(uid, newCourse);

                break;

            case 4:

                System.out.print("Enter Student ID : ");
                int did = sc.nextInt();

                dao.deleteStudent(did);

                break;

            case 5:

                System.out.println("\nThank You...");
                sc.close();
                System.exit(0);

            default:

                System.out.println("\nInvalid Choice");

            }

        }

    }

}