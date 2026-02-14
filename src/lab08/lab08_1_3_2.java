package lab08;
import java.util.Scanner;

public class lab08_1_3_2 {


 public static class Student {

    int id;
    String firstname;
    String lastname;
    int mid;
    int fnl;
    int hw;
    int score;
    char grade;

    // รับข้อมูล
    public void readData() {
        Scanner nb = new Scanner(System.in);

        System.out.print("Enter Your id student : ");
        id = nb.nextInt();

        System.out.print("Enter First Name : ");
        firstname = nb.next();

        System.out.print("Enter Last Name : ");
        lastname = nb.next();

        System.out.print("Enter Midterm[30] : ");
        mid = nb.nextInt();

        System.out.print("Enter Final[30] : ");
        fnl = nb.nextInt();

        System.out.print("Enter Home work[40] : ");
        hw = nb.nextInt();
    }

    // คำนวณคะแนนรวม
    public void findTotal() {
        score = mid + fnl + hw;
    }

    // คำนวณเกรด
    public void computgrade() {
        if (score >= 80)
            grade = 'A';
        else if (score >= 70)
            grade = 'B';
        else if (score >= 60)
            grade = 'C';
        else if (score >= 50)
            grade = 'D';
        else
            grade = 'F';
    }

    // แสดงรายงาน
    public void showReport() {
        System.out.println("-------- Grade Report --------");
        System.out.println("ID : " + id);
        System.out.println("Name : " + firstname + " " + lastname);
        System.out.println("Midterm : " + mid);
        System.out.println("Final : " + fnl);
        System.out.println("Homework : " + hw);
        System.out.println("-------------------------------");
        System.out.println("Total : " + score);
        System.out.println("Grade : " + grade);
        System.out.println("-------------------------------");
    }
    public class Lab08_3 {

        public static void main(String[] args) {

            Student s1 = new Student();

            System.out.println("This program to compute grade");

            s1.readData();
            s1.findTotal();
            s1.computgrade();
            s1.showReport();
        }
    }
  }
}
