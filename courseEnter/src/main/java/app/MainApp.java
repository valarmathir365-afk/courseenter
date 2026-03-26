package app;

import service.*;
import entity.*;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CourseService cs = new CourseService();
        StudentService ss = new StudentService();

        while (true) {

            System.out.println("\n1.Add Course\n2.View Course\n3.Update Course\n4.Delete Course");
            System.out.println("5.Register Student\n6.View Students\n7.Update Student\n8.Delete Student\n9.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    sc.nextLine();
                    System.out.print("Course Name: ");
                    String cname = sc.nextLine();
                    System.out.print("Max Seats: ");
                    int seats = sc.nextInt();
                    cs.add(cname, seats);
                    break;

                case 2:
                    cs.view();
                    break;

                case 3:
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("New Name: ");
                    String n = sc.nextLine();
                    System.out.print("Seats: ");
                    int s = sc.nextInt();
                    cs.update(cid, n, s);
                    break;

                case 4:
                    System.out.print("Course ID: ");
                    cs.delete(sc.nextInt());
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Course ID: ");
                    int c = sc.nextInt();
                    ss.register(new Student(sname, c));
                    break;

                case 6:
                    ss.view();
                    break;

                case 7:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String nm = sc.nextLine();
                    System.out.print("Course ID: ");
                    int cid2 = sc.nextInt();
                    ss.update(new Student(sid, nm, cid2));
                    break;

                case 8:
                    System.out.print("Student ID: ");
                    ss.delete(sc.nextInt());
                    break;

                case 9:
                    System.exit(0);
            }
        }
    }
}