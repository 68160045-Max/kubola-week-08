
package lab08;

import java.util.Scanner;

public class lab08_3_1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ประกาศ Array สำหรับเก็บข้อมูล 10 คน
        int[] id = new int[10];
        String[] name = new String[10];
        int[] mid = new int[10];
        int[] fin = new int[10];
        int[] hw = new int[10];
        int[] total = new int[10];
        char[] grade = new char[10];

        // ===== รับข้อมูล =====
        for (int i = 0; i < 10; i++) {

            System.out.println("Student " + (i + 1));

            System.out.print("Enter ID: ");
            id[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name-Surname: ");
            name[i] = sc.nextLine();

            System.out.print("Enter Midterm (30): ");
            mid[i] = sc.nextInt();

            System.out.print("Enter Final (30): ");
            fin[i] = sc.nextInt();

            System.out.print("Enter Homework (40): ");
            hw[i] = sc.nextInt();

            // คำนวณคะแนนรวม
            total[i] = mid[i] + fin[i] + hw[i];

            // คำนวณเกรด
            if (total[i] >= 80)
                grade[i] = 'A';
            else if (total[i] >= 70)
                grade[i] = 'B';
            else if (total[i] >= 60)
                grade[i] = 'C';
            else if (total[i] >= 50)
                grade[i] = 'D';
            else
                grade[i] = 'F';

            System.out.println();
        }

        // ===== แสดงผล =====
        System.out.println("===== Result =====");

        for (int i = 0; i < 10; i++) {
            System.out.println("Student " + (i + 1));
            System.out.println("ID: " + id[i]);
            System.out.println("Name: " + name[i]);
            System.out.println("Total: " + total[i]);
            System.out.println("Grade: " + grade[i]);
            System.out.println();
        }

        sc.close();
    }
}
