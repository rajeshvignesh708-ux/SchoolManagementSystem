import java.util.Scanner;

// ------------------- Student Class -------------------
class Student {
    int rollNo;
    String name;
    String grade;

    Student(int rollNo, String name, String grade) {
        this.rollNo = rollNo;
        this.name = name;
        this.grade = grade;
    }

    void display() {
        System.out.printf("%-10d %-20s %-10s%n", rollNo, name, grade);
    }
}

// ------------------- Teacher Class -------------------
class Teacher {
    int id;
    String name;
    String subject;

    Teacher(int id, String name, String subject) {
        this.id = id;
        this.name = name;
        this.subject = subject;
    }

    void display() {
        System.out.printf("%-10d %-20s %-15s%n", id, name, subject);
    }
}

// ------------------- Course Class -------------------
class Course {
    int courseId;
    String title;
    int credits;

    Course(int courseId, String title, int credits) {
        this.courseId = courseId;
        this.title = title;
        this.credits = credits;
    }

    void display() {
        System.out.printf("%-10d %-25s %-5d%n", courseId, title, credits);
    }
}

// ------------------- Fee Class -------------------
class Fee {
    int studentRollNo;
    double amount;
    String status; // Paid / Pending

    Fee(int studentRollNo, double amount, String status) {
        this.studentRollNo = studentRollNo;
        this.amount = amount;
        this.status = status;
    }

    void display() {
        System.out.printf("%-10d %-10.2f %-10s%n", studentRollNo, amount, status);
    }
}

// ------------------- Main Class -------------------
public class SchoolManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays for storing data
        Student[] students = new Student[100];
        Teacher[] teachers = new Teacher[50];
        Course[] courses = new Course[50];
        Fee[] fees = new Fee[100];

        int studentCount = 0, teacherCount = 0, courseCount = 0, feeCount = 0;

        while (true) {
            System.out.println("\n===== School Management System =====");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Teachers");
            System.out.println("3. Manage Courses");
            System.out.println("4. Manage Fees");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                // ------------------- Students -------------------
                case 1:
                    System.out.println("\n--- Manage Students ---");
                    System.out.println("1. Add Student");
                    System.out.println("2. View Students");
                    System.out.println("3. Search Student by RollNo");
                    System.out.println("4. Update Student Grade");
                    int stChoice = sc.nextInt();
                    sc.nextLine();
                    if (stChoice == 1) {
                        System.out.print("Enter Roll No: ");
                        int rollNo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Grade: ");
                        String grade = sc.nextLine();
                        students[studentCount++] = new Student(rollNo, name, grade);
                        System.out.println("✅ Student added successfully!");
                    } else if (stChoice == 2) {
                        System.out.printf("%-10s %-20s %-10s%n", "RollNo", "Name", "Grade");
                        for (int i = 0; i < studentCount; i++) students[i].display();
                    } else if (stChoice == 3) {
                        System.out.print("Enter Roll No to Search: ");
                        int searchRoll = sc.nextInt();
                        boolean found = false;
                        for (int i = 0; i < studentCount; i++) {
                            if (students[i].rollNo == searchRoll) {
                                System.out.println("✅ Student Found:");
                                students[i].display();
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println("❌ Student not found!");
                    } else if (stChoice == 4) {
                        System.out.print("Enter Roll No to Update: ");
                        int updateRoll = sc.nextInt();
                        sc.nextLine();
                        boolean updated = false;
                        for (int i = 0; i < studentCount; i++) {
                            if (students[i].rollNo == updateRoll) {
                                System.out.print("Enter New Grade: ");
                                students[i].grade = sc.nextLine();
                                System.out.println("✅ Grade updated successfully!");
                                updated = true;
                                break;
                            }
                        }
                        if (!updated) System.out.println("❌ Student not found!");
                    }
                    break;

                // ------------------- Teachers -------------------
                case 2:
                    System.out.println("\n--- Manage Teachers ---");
                    System.out.println("1. Add Teacher");
                    System.out.println("2. View Teachers");
                    System.out.println("3. Search Teacher by ID");
                    System.out.println("4. Update Teacher Subject");
                    int tChoice = sc.nextInt();
                    sc.nextLine();
                    if (tChoice == 1) {
                        System.out.print("Enter Teacher ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Subject: ");
                        String subject = sc.nextLine();
                        teachers[teacherCount++] = new Teacher(id, name, subject);
                        System.out.println("✅ Teacher added successfully!");
                    } else if (tChoice == 2) {
                        System.out.printf("%-10s %-20s %-15s%n", "ID", "Name", "Subject");
                        for (int i = 0; i < teacherCount; i++) teachers[i].display();
                    } else if (tChoice == 3) {
                        System.out.print("Enter Teacher ID to Search: ");
                        int searchId = sc.nextInt();
                        boolean found = false;
                        for (int i = 0; i < teacherCount; i++) {
                            if (teachers[i].id == searchId) {
                                System.out.println("✅ Teacher Found:");
                                teachers[i].display();
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println("❌ Teacher not found!");
                    } else if (tChoice == 4) {
                        System.out.print("Enter Teacher ID to Update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();
                        boolean updated = false;
                        for (int i = 0; i < teacherCount; i++) {
                            if (teachers[i].id == updateId) {
                                System.out.print("Enter New Subject: ");
                                teachers[i].subject = sc.nextLine();
                                System.out.println("✅ Subject updated successfully!");
                                updated = true;
                                break;
                            }
                        }
                        if (!updated) System.out.println("❌ Teacher not found!");
                    }
                    break;

                // ------------------- Courses -------------------
                case 3:
                    System.out.println("\n--- Manage Courses ---");
                    System.out.println("1. Add Course");
                    System.out.println("2. View Courses");
                    System.out.println("3. Search Course by ID");
                    System.out.println("4. Update Course Credits");
                    int cChoice = sc.nextInt();
                    sc.nextLine();
                    if (cChoice == 1) {
                        System.out.print("Enter Course ID: ");
                        int courseId = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter Credits: ");
                        int credits = sc.nextInt();
                        sc.nextLine();
                        courses[courseCount++] = new Course(courseId, title, credits);
                        System.out.println("✅ Course added successfully!");
                    } else if (cChoice == 2) {
                        System.out.printf("%-10s %-25s %-5s%n", "CourseID", "Title", "Credits");
                        for (int i = 0; i < courseCount; i++) courses[i].display();
                    } else if (cChoice == 3) {
                        System.out.print("Enter Course ID to Search: ");
                        int searchCourse = sc.nextInt();
                        boolean found = false;
                        for (int i = 0; i < courseCount; i++) {
                            if (courses[i].courseId == searchCourse) {
                                System.out.println("✅ Course Found:");
                                courses[i].display();
                                found = true;
                                break;
                            }
                        }
                        if (!found) System.out.println("❌ Course not found!");
                    } else if (cChoice == 4) {
                        System.out.print("Enter Course ID to Update: ");
                        int updateCourse = sc.nextInt();
                        sc.nextLine();
                        boolean updated = false;
                        for (int i = 0; i < courseCount; i++) {
                            if (courses[i].courseId == updateCourse) {
                                System.out.print("Enter New Credits: ");
                                courses[i].credits = sc.nextInt();
                                System.out.println("✅ Credits updated successfully!");
                                updated = true;
                                break;
                            }
                        }
                        if (!updated) System.out.println("❌ Course not found!");
                    }
                    break;

                // ------------------- Fees -------------------
                case 4:
                    System.out.println("\n--- Manage Fees ---");
                    System.out.println("1. Add Fee Record");
                    System.out.println("2. View Fees");
                    System.out.println("3. Update Fee Status");
                    int fChoice = sc.nextInt();
                    sc.nextLine();
                    if (fChoice == 1) {
                        System.out.print("Enter Student Roll No: ");
                        int roll = sc.nextInt();
                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter Status (Paid/Pending): ");
                        String status = sc.nextLine();
                        fees[feeCount++] = new Fee(roll, amount, status);
                        System.out.println("✅ Fee record added successfully!");
                    } else if (fChoice == 2) {
                        System.out.printf("%-10s %-10s %-10s%n", "RollNo", "Amount", "Status");
                        for (int i = 0; i < feeCount; i++) fees[i].display();
                    } else if (fChoice == 3) {
                        System.out.print("Enter Student Roll No to Update Fee: ");
                        int updateRoll = sc.nextInt();
                        sc.nextLine();
                        boolean updated = false;
                        for (int i = 0; i < feeCount; i++) {
                            if (fees[i].studentRollNo == updateRoll) {
                                System.out.print("Enter New Status (Paid/Pending): ");
                                fees[i].status = sc.nextLine();
                                System.out.println("✅ Fee status updated successfully!");
                                updated = true;
                                break;
                            }
                        }
                        if (!updated) System.out.println("❌ Fee record not found!");
                    }
                    break;

                // ------------------- Exit -------------------
                case 5:
                    System.out.println("🚀 Exiting School Management System. Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }
}
