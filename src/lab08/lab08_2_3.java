package lab08;

import java.util.Scanner;

public class lab08_2_3 {

public static class Student {

    int id;
    String name;
    int mid;
    int fin;
    int hw;
    int total;
    char grade;

    // รับข้อมูล
    public void readData(Scanner sc) {

        System.out.print("Enter ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name-Surname: ");
        name = sc.nextLine();

        System.out.print("Enter Midterm (30): ");
        mid = sc.nextInt();

        System.out.print("Enter Final (30): ");
        fin = sc.nextInt();

        System.out.print("Enter Homework (40): ");
        hw = sc.nextInt();

        sc.nextLine(); // เคลียร์บรรทัด
    }

    // คำนวณคะแนนรวม
    public void computeTotal() {
        total = mid + fin + hw;
    }

    // คำนวณเกรด
    public void computeGrade() {
        if (total >= 80)
            grade = 'A';
        else if (total >= 70)
            grade = 'B';
        else if (total >= 60)
            grade = 'C';
        else if (total >= 50)
            grade = 'D';
        else
            grade = 'F';
    }

    // แสดงผล
    public void showReport() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Total: " + total);
        System.out.println("Grade: " + grade);
        System.out.println();
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Student 1");
        s1.readData(sc);
        s1.computeTotal();
        s1.computeGrade();

        System.out.println("\nStudent 2");
        s2.readData(sc);
        s2.computeTotal();
        s2.computeGrade();

        System.out.println("\n===== Result =====");

        System.out.println("Student 1");
        s1.showReport();

        System.out.println("Student 2");
        s2.showReport();

        sc.close();
    }
 }
}

