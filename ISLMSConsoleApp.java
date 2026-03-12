import java.util.*;

// ======================== Base Class ========================
abstract class Person {
    protected String name;
    protected String email;
    protected String phone;

    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters (omitted for brevity – add if needed)
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return "Name: " + name + ", Email: " + email + ", Phone: " + phone;
    }
}

// ======================== Prospect Class ========================
class Prospect extends Person {
    private String status; // e.g., "New", "Contacted", "Applied", "Admitted"

    public Prospect(String name, String email, String phone) {
        super(name, email, phone);
        this.status = "New";
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return super.toString() + ", Status: " + status;
    }
}

// ======================== Student Class ========================
class Student extends Person {
    private int studentId;
    private String major;
    private double gpa;
    private List<String> courses;

    private static int idCounter = 1000;

    public Student(Prospect prospect, String major) {
        super(prospect.name, prospect.email, prospect.phone);
        this.studentId = idCounter++;
        this.major = major;
        this.gpa = 0.0;
        this.courses = new ArrayList<>();
    }

    // Additional constructor for direct creation (if needed)
    public Student(String name, String email, String phone, String major) {
        super(name, email, phone);
        this.studentId = idCounter++;
        this.major = major;
        this.gpa = 0.0;
        this.courses = new ArrayList<>();
    }

    public int getStudentId() { return studentId; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public List<String> getCourses() { return courses; }

    public void addCourse(String course) {
        courses.add(course);
    }

    @Override
    public String toString() {
        return "ID: " + studentId + ", " + super.toString() + ", Major: " + major + ", GPA: " + gpa + ", Courses: " + courses;
    }
}

// ======================== Alumni Class ========================
class Alumni extends Person {
    private int graduationYear;
    private String degree;
    private String currentEmployment;

    public Alumni(Student student, int graduationYear, String degree) {
        super(student.name, student.email, student.phone);
        this.graduationYear = graduationYear;
        this.degree = degree;
        this.currentEmployment = "Not specified";
    }

    public int getGraduationYear() { return graduationYear; }
    public String getDegree() { return degree; }
    public String getCurrentEmployment() { return currentEmployment; }
    public void setCurrentEmployment(String employment) { this.currentEmployment = employment; }

    @Override
    public String toString() {
        return super.toString() + ", Graduated: " + graduationYear + ", Degree: " + degree + ", Employment: " + currentEmployment;
    }
}

// ======================== Lifecycle Manager ========================
class LifecycleManager {
    private List<Prospect> prospects;
    private List<Student> students;
    private List<Alumni> alumni;

    public LifecycleManager() {
        prospects = new ArrayList<>();
        students = new ArrayList<>();
        alumni = new ArrayList<>();
    }

    // ---------- Prospect Operations ----------
    public void addProspect(String name, String email, String phone) {
        prospects.add(new Prospect(name, email, phone));
        System.out.println("Prospect added successfully.");
    }

    public void viewAllProspects() {
        if (prospects.isEmpty()) {
            System.out.println("No prospects found.");
            return;
        }
        System.out.println("\n--- Prospects ---");
        for (int i = 0; i < prospects.size(); i++) {
            System.out.println((i+1) + ". " + prospects.get(i));
        }
    }

    public void updateProspectStatus(int index, String newStatus) {
        if (index >= 0 && index < prospects.size()) {
            prospects.get(index).setStatus(newStatus);
            System.out.println("Status updated.");
        } else {
            System.out.println("Invalid prospect index.");
        }
    }

    public Prospect getProspect(int index) {
        if (index >= 0 && index < prospects.size())
            return prospects.get(index);
        return null;
    }

    public void removeProspect(int index) {
        if (index >= 0 && index < prospects.size()) {
            prospects.remove(index);
            System.out.println("Prospect removed.");
        }
    }

    // ---------- Student Operations ----------
    public void enrollProspectAsStudent(int prospectIndex, String major) {
        Prospect p = getProspect(prospectIndex);
        if (p == null) {
            System.out.println("Invalid prospect.");
            return;
        }
        // Create student from prospect
        Student s = new Student(p, major);
        students.add(s);
        // Remove prospect from list (or optionally keep as "enrolled" status)
        prospects.remove(prospectIndex);
        System.out.println("Student enrolled successfully with ID: " + s.getStudentId());
    }

    public void addStudentDirectly(String name, String email, String phone, String major) {
        Student s = new Student(name, email, phone, major);
        students.add(s);
        System.out.println("Student added directly with ID: " + s.getStudentId());
    }

    public void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n--- Students ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public Student findStudentById(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id)
                return s;
        }
        return null;
    }

    public void updateStudentGPA(int studentId, double newGpa) {
        Student s = findStudentById(studentId);
        if (s != null) {
            s.setGpa(newGpa);
            System.out.println("GPA updated.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void addCourseToStudent(int studentId, String course) {
        Student s = findStudentById(studentId);
        if (s != null) {
            s.addCourse(course);
            System.out.println("Course added.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void changeStudentMajor(int studentId, String newMajor) {
        Student s = findStudentById(studentId);
        if (s != null) {
            s.setMajor(newMajor);
            System.out.println("Major updated.");
        } else {
            System.out.println("Student not found.");
        }
    }

    public void graduateStudent(int studentId, int graduationYear, String degree) {
        Student s = findStudentById(studentId);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        Alumni a = new Alumni(s, graduationYear, degree);
        alumni.add(a);
        students.remove(s);
        System.out.println("Student graduated and moved to alumni.");
    }

    // ---------- Alumni Operations ----------
    public void viewAllAlumni() {
        if (alumni.isEmpty()) {
            System.out.println("No alumni records.");
            return;
        }
        System.out.println("\n--- Alumni ---");
        for (Alumni a : alumni) {
            System.out.println(a);
        }
    }

    public void updateAlumniEmployment(String email, String employment) {
        for (Alumni a : alumni) {
            if (a.getEmail().equalsIgnoreCase(email)) {
                a.setCurrentEmployment(employment);
                System.out.println("Employment updated.");
                return;
            }
        }
        System.out.println("Alumnus not found.");
    }

    // ---------- Reports ----------
    public void showStatistics() {
        System.out.println("\n=== System Statistics ===");
        System.out.println("Prospects: " + prospects.size());
        System.out.println("Students: " + students.size());
        System.out.println("Alumni: " + alumni.size());
    }

    public int getProspectCount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getProspectCount'");
    }

    public int getStudentCount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStudentCount'");
    }

    public int getAlumniCount() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getAlumniCount'");
    }
}

// ======================== Main Class ========================
public class ISLMSConsoleApp {
    private static Scanner scanner = new Scanner(System.in);
    private static LifecycleManager manager = new LifecycleManager();

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("  Integrated Student Lifecycle Management");
        System.out.println("            (Console Version)");
        System.out.println("=========================================");

        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    manageProspects();
                    break;
                case 2:
                    manageStudents();
                    break;
                case 3:
                    manageAlumni();
                    break;
                case 4:
                    manager.showStatistics();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n----- MAIN MENU -----");
        System.out.println("1. Manage Prospects");
        System.out.println("2. Manage Students");
        System.out.println("3. Manage Alumni");
        System.out.println("4. View Statistics");
        System.out.println("5. Exit");
    }

    // ---------- Prospect Management Submenu ----------
    private static void manageProspects() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Prospect Management ---");
            System.out.println("1. Add New Prospect");
            System.out.println("2. View All Prospects");
            System.out.println("3. Update Prospect Status");
            System.out.println("4. Convert Prospect to Student");
            System.out.println("5. Remove Prospect");
            System.out.println("6. Back to Main Menu");
            int choice = readInt("Choose option: ");
            switch (choice) {
                case 1:
                    addProspect();
                    break;
                case 2:
                    manager.viewAllProspects();
                    break;
                case 3:
                    updateProspectStatus();
                    break;
                case 4:
                    convertProspectToStudent();
                    break;
                case 5:
                    removeProspect();
                    break;
                case 6:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addProspect() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        manager.addProspect(name, email, phone);
    }

    private static void updateProspectStatus() {
        manager.viewAllProspects();
        if (manager.getProspectCount() == 0) return;
        int index = readInt("Enter prospect number to update: ") - 1;
        System.out.print("Enter new status (e.g., New, Contacted, Applied, Admitted): ");
        String status = scanner.nextLine();
        manager.updateProspectStatus(index, status);
    }

    private static void convertProspectToStudent() {
        manager.viewAllProspects();
        if (manager.getProspectCount() == 0) return;
        int index = readInt("Enter prospect number to enroll: ") - 1;
        System.out.print("Enter major for student: ");
        String major = scanner.nextLine();
        manager.enrollProspectAsStudent(index, major);
    }

    private static void removeProspect() {
        manager.viewAllProspects();
        if (manager.getProspectCount() == 0) return;
        int index = readInt("Enter prospect number to remove: ") - 1;
        manager.removeProspect(index);
    }

    // ---------- Student Management Submenu ----------
    private static void manageStudents() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student Directly");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student GPA");
            System.out.println("4. Add Course to Student");
            System.out.println("5. Change Student Major");
            System.out.println("6. Graduate Student (move to Alumni)");
            System.out.println("7. Back to Main Menu");
            int choice = readInt("Choose option: ");
            switch (choice) {
                case 1:
                    addStudentDirectly();
                    break;
                case 2:
                    manager.viewAllStudents();
                    break;
                case 3:
                    updateStudentGPA();
                    break;
                case 4:
                    addCourseToStudent();
                    break;
                case 5:
                    changeStudentMajor();
                    break;
                case 6:
                    graduateStudent();
                    break;
                case 7:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void addStudentDirectly() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter major: ");
        String major = scanner.nextLine();
        manager.addStudentDirectly(name, email, phone, major);
    }

    private static void updateStudentGPA() {
        manager.viewAllStudents();
        if (manager.getStudentCount() == 0) return;
        int id = readInt("Enter Student ID to update GPA: ");
        double gpa = readDouble("Enter new GPA: ");
        manager.updateStudentGPA(id, gpa);
    }

    private static void addCourseToStudent() {
        manager.viewAllStudents();
        if (manager.getStudentCount() == 0) return;
        int id = readInt("Enter Student ID: ");
        System.out.print("Enter course name: ");
        String course = scanner.nextLine();
        manager.addCourseToStudent(id, course);
    }

    private static void changeStudentMajor() {
        manager.viewAllStudents();
        if (manager.getStudentCount() == 0) return;
        int id = readInt("Enter Student ID: ");
        System.out.print("Enter new major: ");
        String major = scanner.nextLine();
        manager.changeStudentMajor(id, major);
    }

    private static void graduateStudent() {
        manager.viewAllStudents();
        if (manager.getStudentCount() == 0) return;
        int id = readInt("Enter Student ID to graduate: ");
        int year = readInt("Enter graduation year: ");
        System.out.print("Enter degree earned: ");
        String degree = scanner.nextLine();
        manager.graduateStudent(id, year, degree);
    }

    // ---------- Alumni Management Submenu ----------
    private static void manageAlumni() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Alumni Management ---");
            System.out.println("1. View All Alumni");
            System.out.println("2. Update Alumni Employment");
            System.out.println("3. Back to Main Menu");
            int choice = readInt("Choose option: ");
            switch (choice) {
                case 1:
                    manager.viewAllAlumni();
                    break;
                case 2:
                    updateAlumniEmployment();
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void updateAlumniEmployment() {
        manager.viewAllAlumni();
        if (manager.getAlumniCount() == 0) return;
        System.out.print("Enter alumnus email: ");
        String email = scanner.nextLine();
        System.out.print("Enter current employment: ");
        String employment = scanner.nextLine();
        manager.updateAlumniEmployment(email, employment);
    }

    // ---------- Helper Methods ----------
    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. " + prompt);
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}

// Add these helper methods in LifecycleManager for counts:
// (Add the following methods inside LifecycleManager class)
// public int getProspectCount() { return prospects.size(); }
// public int getStudentCount() { return students.size(); }
// public int getAlumniCount() { return alumni.size(); }