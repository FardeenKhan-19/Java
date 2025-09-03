package Experiments;

import java.util.Scanner;

/*
      AIM:
        Create a Java program to model a student system that demonstrates
        different types of inheritance:
        • Use Single Inheritance where Student inherits from a Person.
        • Use Multilevel Inheritance by creating a GraduateStudent that extends
        Student.
        • Demonstrate Method Overriding by redefining a method in subclasses.
        • Simulate Multiple Inheritance using interfaces to add extra features
        like ScholarshipHolder and SportsPlayer.
        • Each class or interface should contribute additional information or
        behavior to the student entity.
        Name: Fardeen Firoz Khan
        UIN: 241P096
*/
//Base class
class Person {
    protected String name;

    public Person(String name) {
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
    }
}

//Single Inheritance: Student inherits from Person
class SE_1Student extends Person {
    protected int rollNumber;

    public SE_1Student(String name, int rollNumber) {
        super(name);
        this.rollNumber = rollNumber;
    }

    // Overridable method
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Roll Number: " + rollNumber);
    }
}

//Multilevel Inheritance: GraduateStudent inherits from Student
class GraduateStudent extends SE_1Student {
    private String specialization;

    public GraduateStudent(String name, int rollNumber, String specialization) {
        super(name, rollNumber);
        this.specialization = specialization;
    }

    // Method Overriding (Runtime Polymorphism)
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
    }
}

//Interface 1: for multiple inheritance
interface ScholarshipHolder {
    void displayScholarshipAmount();
}

//Interface 2: for multiple inheritance
interface SportsPlayer {
    void displaySport();
}

//Class implementing multiple interfaces
class AllRounderStudent extends GraduateStudent implements ScholarshipHolder,
        SportsPlayer {
    private double scholarshipAmount;
    private String sport;

    public AllRounderStudent(String name, int rollNumber, String specialization,
                             double scholarshipAmount, String sport) {
        super(name, rollNumber, specialization);
        this.scholarshipAmount = scholarshipAmount;
        this.sport = sport;
    }

    @Override
    public void displayScholarshipAmount() {
        System.out.println("Scholarship Amount: $" + scholarshipAmount);
    }

    @Override
    public void displaySport() {
        System.out.println("Sport: " + sport);
    }

    // Overriding displayInfo to add more details
    @Override
    public void displayInfo() {
        super.displayInfo(); // call GraduateStudent's displayInfo
        displayScholarshipAmount();
        displaySport();
    }
}

//Main class to run the demo
public class Lab_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // --- Get Graduate Student Info from User ---
        System.out.println("=== Enter Graduate Student Info ===");
        System.out.print("Enter Name: ");
        String gradName = input.nextLine();

        System.out.print("Enter Roll Number: ");
        int gradRoll = input.nextInt();
        input.nextLine(); // Consume the newline character

        System.out.print("Enter Specialization: ");
        String gradSpec = input.nextLine();

        // Create GraduateStudent object
        GraduateStudent gradStudent = new GraduateStudent(gradName, gradRoll, gradSpec);

        System.out.println("\n--- Displaying Graduate Student Details ---");
        gradStudent.displayInfo();

        System.out.println("\n=========================================\n");

        // --- Get All-Rounder Student Info from User ---
        System.out.println("=== Enter All-Rounder Student Info ===");
        System.out.print("Enter Name: ");
        String allRounderName = input.nextLine();

        System.out.print("Enter Roll Number: ");
        int allRounderRoll = input.nextInt();
        input.nextLine(); // Consume the newline character

        System.out.print("Enter Specialization: ");
        String allRounderSpec = input.nextLine();

        System.out.print("Enter Scholarship Amount: ");
        double scholarship = input.nextDouble();
        input.nextLine(); // Consume the newline character

        System.out.print("Enter Sport: ");
        String sport = input.nextLine();

        // Create AllRounderStudent object
        AllRounderStudent allRounder = new AllRounderStudent(allRounderName, allRounderRoll,
                allRounderSpec, scholarship, sport);

        System.out.println("\n--- Displaying All-Rounder Student Details ---");
        allRounder.displayInfo(); // Demonstrates runtime polymorphism

        input.close(); // Close the scanner to prevent resource leaks
    }
}
