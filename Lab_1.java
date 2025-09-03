/*
  Name: Fardeen Firoz Khan
  Aim: Create a Java program to manage student information in a school.
  UIN: 241P096
*/

package Experiments;

import java.util.Scanner;

class Student {
    private String name;
    private int rollnumber;
    private char grade;

    public Student(String name, int rollnumber, char grade) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.grade = grade;
    }

    public void displayDetails() {
        System.out.println("--------------------------------");
        System.out.println("Name     : " + name);
        System.out.println("Roll No  : " + rollnumber);
        System.out.println("Grade    : " + grade);
        System.out.println("--------------------------------");
    }
}

public class Lab_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for first student
        System.out.println("Enter details for Student 1:");
        System.out.print("Name: ");
        String name1 = scanner.nextLine();
        System.out.print("Roll Number: ");
        int roll1 = scanner.nextInt();
        System.out.print("Grade: ");
        char grade1 = scanner.next().charAt(0);
        scanner.nextLine(); // consume leftover newline

        // Input for second student
        System.out.println("\nEnter details for Student 2:");
        System.out.print("Name: ");
        String name2 = scanner.nextLine();
        System.out.print("Roll Number: ");
        int roll2 = scanner.nextInt();
        System.out.print("Grade: ");
        char grade2 = scanner.next().charAt(0);

        // Create student objects
        Student student1 = new Student(name1, roll1, grade1);
        Student student2 = new Student(name2, roll2, grade2);

        // Display details
        student1.displayDetails();
        student2.displayDetails();

        scanner.close();
    }
}