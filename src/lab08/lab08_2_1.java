package lab08;

import java.util.Scanner;

public class lab08_2_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ตัวแปรของนิสิตคนที่ 1
        int id1, mid1, fin1, hw1, total1;
        String name1;
        char grade1;

        // ตัวแปรของนิสิตคนที่ 2
        int id2, mid2, fin2, hw2, total2;
        String name2;
        char grade2;

        // ===== รับข้อมูลคนที่ 1 =====
        System.out.println("Student 1");
        System.out.print("Enter ID: ");
        id1 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name-Surname: ");
        name1 = sc.nextLine();

        System.out.print("Enter Midterm (30): ");
        mid1 = sc.nextInt();

        System.out.print("Enter Final (30): ");
        fin1 = sc.nextInt();

        System.out.print("Enter Homework (40): ");
        hw1 = sc.nextInt();

        total1 = mid1 + fin1 + hw1;

        if (total1 >= 80)
            grade1 = 'A';
        else if (total1 >= 70)
            grade1 = 'B';
        else if (total1 >= 60)
            grade1 = 'C';
        else if (total1 >= 50)
            grade1 = 'D';
        else
            grade1 = 'F';

        System.out.println();

        // ===== รับข้อมูลคนที่ 2 =====
        System.out.println("Student 2");
        System.out.print("Enter ID: ");
        id2 = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name-Surname: ");
        name2 = sc.nextLine();

        System.out.print("Enter Midterm (30): ");
        mid2 = sc.nextInt();

        System.out.print("Enter Final (30): ");
        fin2 = sc.nextInt();

        System.out.print("Enter Homework (40): ");
        hw2 = sc.nextInt();

        total2 = mid2 + fin2 + hw2;

        if (total2 >= 80)
            grade2 = 'A';
        else if (total2 >= 70)
            grade2 = 'B';
        else if (total2 >= 60)
            grade2 = 'C';
        else if (total2 >= 50)
            grade2 = 'D';
        else
            grade2 = 'F';

        // ===== แสดงผล =====
        System.out.println("\n===== Result =====");

        System.out.println("Student 1");
        System.out.println("ID: " + id1);
        System.out.println("Name: " + name1);
        System.out.println("Total: " + total1);
        System.out.println("Grade: " + grade1);

        System.out.println();

        System.out.println("Student 2");
        System.out.println("ID: " + id2);
        System.out.println("Name: " + name2);
        System.out.println("Total: " + total2);
        System.out.println("Grade: " + grade2);

        sc.close();
    }
}
