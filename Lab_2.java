/*
  Name: Fardeen Firoz Khan
  Aim: Create a Java program to manage student information in a school.
  UIN: 241P096
*/
package Experiments;

import java.util.Scanner;

class SE_Student {
    private String name;
    private int rollnumber;
    private String subject;
    private int marks;

    public SE_Student(String name, int rollnumber) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.marks = -1;
    }

    public SE_Student(String name, int rollnumber, String subject, int marks) {
        this.name = name;
        this.rollnumber = rollnumber;
        this.subject = subject;
        this.marks = marks;
    }

    public void display() {
        System.out.println("Name    : " + name);
        System.out.println("Roll No : " + rollnumber);
        System.out.println("--------------------------------");
    }

    public void display(boolean showMarks) {
        display();
        System.out.println("Subject : " + subject);

        if (showMarks && marks != -1) {
            System.out.println("Marks   : " + marks);
        } else if (showMarks) {
            System.out.println("Marks not available!!");
        }
    }
}

public class Lab_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input for basic student
        System.out.println("Enter basic student info:");
        System.out.print("Name: ");
        String nameBasic = scanner.nextLine();
        System.out.print("Roll Number: ");
        int rollBasic = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline

        SE_Student basic = new SE_Student(nameBasic, rollBasic);

        // Input for detailed student
        System.out.println("\nEnter detailed student info:");
        System.out.print("Name: ");
        String nameDetail = scanner.nextLine();
        System.out.print("Roll Number: ");
        int rollDetail = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        System.out.print("Subject: ");
        String subject = scanner.nextLine();
        System.out.print("Marks: ");
        int marks = scanner.nextInt();

        SE_Student detail = new SE_Student(nameDetail, rollDetail, subject, marks);

        // Displaying info
        System.out.println("\nBasic info:");
        basic.display();

        System.out.println("\nDetailed info:");
        detail.display(true);

        scanner.close();
    }
}