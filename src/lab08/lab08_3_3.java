package lab08;

import java.util.Scanner;

public class lab08_3_3 {

    // ทำให้เป็น static nested class
    public static class Student {

        int id;
        String name;
        int mid;
        int fin;
        int hw;
        int total;
        char grade;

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

            sc.nextLine();
        }

        public void computeTotal() {
            total = mid + fin + hw;
        }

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

        public void showReport(int index) {
            System.out.println("Student " + (index + 1));
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Total: " + total);
            System.out.println("Grade: " + grade);
            System.out.println();
        }
    }

    // main ต้องอยู่ในคลาสหลัก
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[10];

        for (int i = 0; i < 10; i++) {
            students[i] = new Student();
        }

        for (int i = 0; i < 10; i++) {
            System.out.println("Student " + (i + 1));
            students[i].readData(sc);
            students[i].computeTotal();
            students[i].computeGrade();
            System.out.println();
        }

        System.out.println("===== Result =====");

        for (int i = 0; i < 10; i++) {
            students[i].showReport(i);
        }

        sc.close();
    }
}
