
package p1;

import java.util.ArrayList;
import java.util.Scanner;

// Student Class
class Student {
    int rollNo;
    String name;
    int age;
    String studentClass;
    String address;
    String parentName;
    String phone;

    // Student Constructor
    Student(int rollNo, String name, int age, String studentClass,
            String address, String parentName, String phone) {

        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.studentClass = studentClass;
        this.address = address;
        this.parentName = parentName;
        this.phone = phone;
    }

    // Display Student Details
    void displayStudent() {
        System.out.println("\n----- Student Details -----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Name        : " + name);
        System.out.println("Age         : " + age);
        System.out.println("Class       : " + studentClass);
        System.out.println("Address     : " + address);
        System.out.println("Parent Name : " + parentName);
        System.out.println("Phone       : " + phone);
    }
}

// Teacher Class
class Teacher {
    int teacherId;
    String name;
    String subject;
    String phone;

    Teacher(int teacherId, String name, String subject, String phone) {
        this.teacherId = teacherId;
        this.name = name;
        this.subject = subject;
        this.phone = phone;
    }

    void displayTeacher() {
        System.out.println("\n----- Teacher Details -----");
        System.out.println("Teacher ID : " + teacherId);
        System.out.println("Name       : " + name);
        System.out.println("Subject    : " + subject);
        System.out.println("Phone      : " + phone);
    }
}

// Attendance Class
class Attendance {
    int rollNo;
    String date;
    String status;

    Attendance(int rollNo, String date, String status) {
        this.rollNo = rollNo;
        this.date = date;
        this.status = status;
    }

    void displayAttendance() {
        System.out.println("\n----- Attendance Details -----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Date        : " + date);
        System.out.println("Status      : " + status);
    }
}

// Fees Class
class Fee {
    int rollNo;
    double amount;
    String month;
    String status;

    Fee(int rollNo, double amount, String month, String status) {
        this.rollNo = rollNo;
        this.amount = amount;
        this.month = month;
        this.status = status;
    }

    void displayFee() {
        System.out.println("\n----- Fees Details -----");
        System.out.println("Roll Number : " + rollNo);
        System.out.println("Amount      : " + amount);
        System.out.println("Month       : " + month);
        System.out.println("Status      : " + status);
    }
}

// Main Class
public class SchoolManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ArrayLists
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Teacher> teachers = new ArrayList<>();
        ArrayList<Attendance> attendanceList = new ArrayList<>();
        ArrayList<Fee> feesList = new ArrayList<>();

        // Adding 3 Sample Student Records
        students.add(new Student(
            101, "Rahul", 18, "12th",
            "Nagpur", "Ramesh", "9876543210"
        ));

        students.add(new Student(
            102, "Amit", 17, "11th",
            "Pune", "Suresh", "9876543211"
        ));

        students.add(new Student(
            103, "Priya", 18, "12th",
            "Mumbai", "Sunita", "9876543212"
        ));

        // Adding 2 Sample Teacher Records
        teachers.add(new Teacher(
            201, "Mr. Sharma", "Mathematics", "9876543213"
        ));

        teachers.add(new Teacher(
            202, "Mrs. Patil", "English", "9876543214"
        ));

        int choice;

        do {
            System.out.println("\n=================================");
            System.out.println("     SCHOOL MANAGEMENT SYSTEM");
            System.out.println("=================================");
            System.out.println("1. School Information");
            System.out.println("2. Add Student");
            System.out.println("3. Display Students");
            System.out.println("4. Add Teacher");
            System.out.println("5. Display Teachers");
            System.out.println("6. Mark Attendance");
            System.out.println("7. Display Attendance");
            System.out.println("8. Add Fees Record");
            System.out.println("9. Display Fees Records");
            System.out.println("10. Exit");
            System.out.println("=================================");

            System.out.print("Enter Your Choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please Enter a Valid Number!");
                sc.nextLine();
                choice = 0;
                continue;
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                // 1. School Information
                case 1: {
                    System.out.println("\n----- School Information -----");
                    System.out.println("School Name : ABC Public School");
                    System.out.println("Location    : Nagpur, Maharashtra");
                    System.out.println("Principal   : Mr. Sharma");
                    System.out.println("Contact     : 9876543210");
                    System.out.println("Established : 2005");
                    break;
                }

                // 2. Add Student
                case 2: {
                    System.out.println("\n----- Add Student -----");

                    System.out.print("Enter Roll Number: ");
                    int rollNo = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;

                    for (Student s : students) {
                        if (s.rollNo == rollNo) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Roll Number Already Exists!");
                        break;
                    }

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Class: ");
                    String studentClass = sc.nextLine();

                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();

                    System.out.print("Enter Parent Name: ");
                    String parentName = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    students.add(new Student(
                        rollNo, name, age, studentClass,
                        address, parentName, phone
                    ));

                    System.out.println("Student Added Successfully!");
                    break;
                }

                // 3. Display Students
                case 3: {
                    System.out.println("\n----- Display All Students -----");

                    if (students.isEmpty()) {
                        System.out.println("No Student Records Found!");
                    } else {
                        System.out.println("Total Students: " + students.size());

                        for (Student s : students) {
                            s.displayStudent();
                        }
                    }
                    break;
                }

                // 4. Add Teacher
                case 4: {
                    System.out.println("\n----- Add Teacher -----");

                    System.out.print("Enter Teacher ID: ");
                    int teacherId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Teacher Name: ");
                    String teacherName = sc.nextLine();

                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String teacherPhone = sc.nextLine();

                    teachers.add(new Teacher(
                        teacherId, teacherName, subject, teacherPhone
                    ));

                    System.out.println("Teacher Added Successfully!");
                    break;
                }

                // 5. Display Teachers
                case 5: {
                    System.out.println("\n----- Display Teachers -----");

                    if (teachers.isEmpty()) {
                        System.out.println("No Teacher Records Found!");
                    } else {
                        for (Teacher t : teachers) {
                            t.displayTeacher();
                        }
                    }
                    break;
                }

                // 6. Mark Attendance
                case 6: {
                    System.out.println("\n----- Mark Attendance -----");

                    System.out.print("Enter Student Roll Number: ");
                    int attendanceRoll = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.rollNo == attendanceRoll) {
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                        break;
                    }

                    System.out.print("Enter Date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Status (Present/Absent): ");
                    String status = sc.nextLine();

                    if (!status.equalsIgnoreCase("Present")
                            && !status.equalsIgnoreCase("Absent")) {
                        System.out.println("Invalid Attendance Status!");
                        break;
                    }

                    attendanceList.add(new Attendance(
                        attendanceRoll, date, status
                    ));

                    System.out.println("Attendance Marked Successfully!");
                    break;
                }

                // 7. Display Attendance
                case 7: {
                    System.out.println("\n----- Display Attendance -----");

                    if (attendanceList.isEmpty()) {
                        System.out.println("No Attendance Records Found!");
                    } else {
                        for (Attendance a : attendanceList) {
                            a.displayAttendance();
                        }
                    }
                    break;
                }

                // 8. Add Fees Record
                case 8: {
                    System.out.println("\n----- Add Fees Record -----");

                    System.out.print("Enter Student Roll Number: ");
                    int feeRoll = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.rollNo == feeRoll) {
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                        sc.nextLine();
                        break;
                    }

                    System.out.print("Enter Fees Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    if (amount <= 0) {
                        System.out.println("Amount Must Be Greater Than Zero!");
                        break;
                    }

                    System.out.print("Enter Month: ");
                    String month = sc.nextLine();

                    System.out.print("Enter Fees Status (Paid/Pending): ");
                    String feeStatus = sc.nextLine();

                    if (!feeStatus.equalsIgnoreCase("Paid")
                            && !feeStatus.equalsIgnoreCase("Pending")) {
                        System.out.println("Invalid Fees Status!");
                        break;
                    }

                    feesList.add(new Fee(
                        feeRoll, amount, month, feeStatus
                    ));

                    System.out.println("Fees Record Added Successfully!");
                    break;
                }

                // 9. Display Fees Records
                case 9: {
                    System.out.println("\n----- Display Fees Records -----");

                    if (feesList.isEmpty()) {
                        System.out.println("No Fees Records Found!");
                    } else {
                        for (Fee f : feesList) {
                            f.displayFee();
                        }
                    }
                    break;
                }

                // 10. Exit
                case 10: {
                    System.out.println("\nThank You For Using School Management System!");
                    break;
                }

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }

        } while (choice != 10);

        sc.close();
    }
}
