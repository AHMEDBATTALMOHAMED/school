/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package school_1;

/**
 *
 * @author Ms
 */
import java.util.Scanner;

public class School_1 {

    

    

    public static void main(String[] args) {
        
   
        Scanner in = new Scanner(System.in);

       Student[] students = new Student[5];

       
for (int i = 0; i < students.length; i++) {

    int id;
    boolean exists;

    do {
        System.out.println("Enter student ID:");
        id = in.nextInt();

        exists = false;

        for (int j = 0; j < i; j++) {
            if (students[j].getId() == id) {
                exists = true;
                System.out.println("ID already exists. Try again.");
                break;
            }
        }

    } while (exists);

    in.nextLine();

    System.out.println("Enter student name:");
    String name = in.nextLine();

    double math;
    do {
        System.out.println("Enter Math grade:");
        math = in.nextDouble();

        if (math < 0 || math > 100) {
            System.out.println("Invalid grade.");
        }
    } while (math < 0 || math > 100);

    double science;
    do {
        System.out.println("Enter Science grade:");
        science = in.nextDouble();

        if (science < 0 || science > 100) {
            System.out.println("Invalid grade.");
        }
    } while (science < 0 || science > 100);

    students[i] = new Student(id, name, math, science);
}
in.nextLine();

        int choice;

        do {

            System.out.println("1. Display All Students");
System.out.println("2. Search Student by ID");
System.out.println("3. Update Grades");
System.out.println("4. Highest Average");
System.out.println("5. Display Passed Students");
System.out.println("6. Pass/Fail Totals");
System.out.println("0. Exit");

            System.out.println("Enter your choice:");
            choice = in.nextInt();
            in.nextLine();
            boolean found;
    switch (choice) {


    case 1:
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
            System.out.println("----------------");
        }
        break;

    case 2:
        System.out.println("Enter ID:");
        int searchId = in.nextInt();
        found = false;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == searchId) {
                students[i].displayInfo();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
        break;

    case 3:
        System.out.println("Enter student ID:");
        int updateId = in.nextInt();
        found = false;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == updateId) {
                double math, science;

                do {
                    System.out.println("Enter new Math grade:");
                    math = in.nextDouble();
                    if (math < 0 || math > 100)
                        System.out.println("Invalid grade.");
                } while (math < 0 || math > 100);

                do {
                    System.out.println("Enter new Science grade:");
                    science = in.nextDouble();
                    if (science < 0 || science > 100)
                        System.out.println("Invalid grade.");
                } while (science < 0 || science > 100);

                students[i].setMathGrade(math);
                students[i].setScienceGrade(science);
                System.out.println("Grades updated.");
                found = true;
                break;
            }
        }

        if (!found) System.out.println("Student not found.");
        break;

    case 4:
        Student highest = students[0];

        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > highest.getAverage()) {
                highest = students[i];
            }
        }

        System.out.println("Highest Average Student:");
        highest.displayInfo();
        break;

    case 5:
        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                students[i].displayInfo();
            }
        }
        break;

    case 6:
        int passed = 0;
        int failed = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                passed++;
            } else {
                failed++;
            }
        }

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        break;

    case 0:
        System.out.println("Program Ended.");
        break;

    default:
        System.out.println("Invalid choice.");
    }


        } while (choice != 0);

        in.close();
    }
}


    

