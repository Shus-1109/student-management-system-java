package main;

import dao.StudentDAO;
import model.Student;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== Student Management =====");
            System.out.println("1. Add Student");
            System.out.println("2. Update Student");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student by RegNo");
            System.out.println("5. List All Students");
            System.out.println("6. Search by Name");
            System.out.println("7. Exit");

            System.out.print("Choose: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Reg No: ");
                    int reg_no = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Branch: ");
                    String branch = sc.nextLine();

                    dao.addStudent(new Student( name,reg_no, branch));
                    break;

                case 2:
                    System.out.print("Reg No: ");
                    int r = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Branch: ");
                    String b = sc.nextLine();

                    dao.updateStudent(r, b);
                    break;

                case 3:
                    System.out.print("Reg No: ");
                    dao.deleteStudent(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Reg No: ");
                    dao.searchStudent(sc.nextInt());
                    break;

                case 5:
                    dao.listAllStudents();
                    break;
                    
                case 6:
                    System.out.print("Enter name: ");
                    dao.searchByName(sc.nextLine());
                    break;


                case 7:
                    System.exit(0);
            }
        }
    }
}
