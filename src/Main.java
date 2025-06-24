import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Main {
    private static Map<String, User> useremail = new HashMap<>();
    private static Map<String, Student> students = new HashMap<>();
    private static Map<String, Professor> professors = new HashMap<>();
    static List<Course> catalog = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Course> prereq1 = new ArrayList<>();
        List<Course> prereq2 = new ArrayList<>();
        List<Course> prereq3 = new ArrayList<>();

        Course cs101 = new Course("CS101", "IP", null, 4, prereq1, "MWF 9-10AM");
        Course cs102 = new Course("CS102", "M I", null, 4, prereq1, "MWF 10-11AM");
        Course cs103 = new Course("CS103", "COM", null, 4, prereq1, "MWF 11AM-12PM");
        Course cs104 = new Course("CS104", "HCI", null, 4, prereq1, "MWF 1-2PM");
        Course cs105 = new Course("CS105", "DC", null, 4, prereq1, "MWF 2-3PM");

        catalog.add(cs101);
        catalog.add(cs102);
        catalog.add(cs103);
        catalog.add(cs104);
        catalog.add(cs105);

        prereq2.add(cs101);
        prereq2.add(cs102);
        prereq2.add(cs103);
        prereq2.add(cs104);
        prereq2.add(cs105);

        Course cs201 = new Course("CS201", "DSA", null, 4, prereq2, "TTh 10-11:30AM");
        Course cs202 = new Course("CS202", "M II", null, 4, prereq2, "TTh 11:30AM-1PM");
        Course cs203 = new Course("CS203", "DDV", null, 4, prereq2, "TTh 1-2:30PM");
        Course cs204 = new Course("CS204", "VDC", null, 4, prereq2, "TTh 2:30-4PM");
        Course cs205 = new Course("CS205", "CO", null, 4, prereq2, "TTh 4-5:30PM");

        catalog.add(cs201);
        catalog.add(cs202);
        catalog.add(cs203);
        catalog.add(cs204);
        catalog.add(cs205);

        prereq3.add(cs201);
        prereq3.add(cs202);
        prereq3.add(cs203);
        prereq3.add(cs204);
        prereq3.add(cs205);

        Course cs301 = new Course("CS301", "AP", null, 4, prereq3, "MW 1-2:30PM");
        Course cs302 = new Course("CS302", "M 3", null, 4, prereq3, "TTh 1-2:30PM");
        Course cs303 = new Course("CS303", "OS", null, 4, prereq3, "MWF 11AM-12PM");
        Course cs304 = new Course("CS304", "DPP", null, 4, prereq3, "TTh 3-4:30PM");
        Course cs305 = new Course("CS305", "RMSSD", null, 4, prereq3, "MW 2:30-4PM");

        catalog.add(cs301);
        catalog.add(cs302);
        catalog.add(cs303);
        catalog.add(cs304);
        catalog.add(cs305);

        loadUsers();
        while(true){
            System.out.println("welcome to ERP system");
            System.out.println("1. Signup");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("enter 1/2/3: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch(choice){
                case 1:
                    signUp(scanner);
                    break;
                case 2:
                    loginUser(scanner);
                    break;
                case 3:
                    System.out.println("exiting...");
                    scanner.close();
                    return;
                default:
                    System.out.println("invalid enter 1/2/3");
            }
        }
    }

    private static void loadUsers() {
        for (Map.Entry<String, Student> entry : students.entrySet()) {
            Student student = entry.getValue();
            useremail.put(student.getEmail(), student);
        }
        for (Map.Entry<String, Professor> entry : professors.entrySet()) {
            Professor prof = entry.getValue();
            useremail.put(prof.getEmail(), prof);
        }
    }

    public static void signUp(Scanner scanner){
        System.out.print("signup (student/professor/administrator/ta): ");
        String role = scanner.nextLine();
        System.out.print("name: ");
        String name = scanner.nextLine();
        System.out.print("email: ");
        String email = scanner.nextLine();
        System.out.print("password: ");
        String password = scanner.nextLine();
        if (useremail.containsKey(email)) {
            System.out.println("user with this email exists.");
            return;
        }

        User user = null;
        try {
            if (role.equalsIgnoreCase("student")){
                user = new Student(email, password, name);
                students.put(email, (Student) user);
            } else if (role.equalsIgnoreCase("professor")){
                user = new Professor(email, password, name);
                professors.put(email, (Professor) user);
            } else if (role.equalsIgnoreCase("administrator")){
                user = new Administrator(email, password, name);
            } else if (role.equalsIgnoreCase("ta")){
                user = new TA(email, password, name);
                students.put(email, (Student) user);
            } else {
                throw new InvalidLoginException("invalid role.");
            }
            useremail.put(email, user);
            System.out.println(role + " signed up done.");
        } catch (
                InvalidLoginException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void loginUser(Scanner scanner) {
        System.out.print("email: ");
        String email = scanner.nextLine();
        System.out.print("password: ");
        String password = scanner.nextLine();
        User user = useremail.get(email);
        try {
            if (user != null && user.verifyLogin(email, password)){
                if (user instanceof TA){
                    taInterface((TA) user, scanner);
                } else if (user instanceof Professor){
                    professorInterface((Professor) user, scanner);
                } else if (user instanceof Administrator){
                    adminInterface((Administrator) user, scanner);
                } else if (user instanceof Student){
                    studentInterface((Student) user, scanner);
                } else {
                    System.out.println("invalid user role.");
                }
            }
        } catch (InvalidLoginException e) {
            System.out.println(e.getMessage());
        }
    }

    private static Course getCrsByCode(String crsCode) {
        for (Course crs : Main.catalog) {
            if (crs.getCrsCode().equalsIgnoreCase(crsCode)){
                return crs;
            }
        }
        return null;
    }

    private static void taInterface(TA ta, Scanner scanner) {
        while (true) {
            System.out.println("\nTA mode:");
            System.out.println("1. View Courses");
            System.out.println("2. Register for course");
            System.out.println("3. View registered courses");
            System.out.println("4. Drop course");
            System.out.println("5. View schedule");
            System.out.println("6. Track academic progress");
            System.out.println("7. Get completed courses");
            System.out.println("8. Submit complaint");
            System.out.println("9. View complaint status");
            System.out.println("10. Give text feedback");
            System.out.println("11. Give num feedback");
            System.out.println("12. View grades of student of 1st sem");
            System.out.println("13. Assign grade to student");
            System.out.println("14. Logout");
            System.out.print("enter: ");
            String choiceStr = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e){
                System.out.println("invalid enter(1-14)");
                continue;
            }
            switch (choice){
                case 1:
                    ta.viewCrs();
                    break;
                case 2:
                    System.out.println("available Courses:");
                    for (Course c : Main.catalog) {
                        System.out.println(c.getCrsCode()+ ": " +c.getCrsTitle());
                    }
                    System.out.print("Enter course code: ");
                    String crsCode = scanner.nextLine().toUpperCase();
                    Course crsToEnroll = getCrsByCode(crsCode);
                    if (crsToEnroll != null) {
                        ta.registerCrs(crsToEnroll);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 3:
                    ta.viewEnrolledCourses();
                    break;
                case 4:
                    System.out.println("enrolled Courses:");
                    for (Course c : ta.getRegisteredCourses()) {
                        System.out.println(c.getCrsCode() + ": " + c.getCrsTitle());
                    }
                    System.out.print("enter coursecode to drop: ");
                    String crscode = scanner.nextLine().toUpperCase();
                    Course crsToDrop = getCrsByCode(crscode);
                    if (crsToDrop != null){
                        try {
                            ta.dropCrs(crsToDrop);
                        } catch (DropDeadlinePassedException e){
                            throw new RuntimeException(e);
                        }
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 5:
                    ta.viewSched();
                    break;
                case 6:
                    ta.acadProgress();
                    break;
                case 7:
                    ta.getCompletedCourses();
                    break;
                case 8:
                    System.out.print("complaint: ");
                    String detail = scanner.nextLine();
                    ta.submitComplaint(detail);
                    break;
                case 9:
                    ta.complaintStatus();
                    break;
                case 10:
                    System.out.print("coursecode: ");
                    String codeForTxtFdbk = scanner.nextLine();
                    Course crsForTxtFdbk = getCrsByCode(codeForTxtFdbk);
                    if (crsForTxtFdbk != null) {
                        System.out.print("text feedback: ");
                        String txtFdbk = scanner.nextLine();
                        ta.giveTxtFdbk(crsForTxtFdbk, txtFdbk);
                    } else {
                        System.out.println("Course not found.");
                    }
                    break;
                case 11:
                    System.out.print("coursecode: ");
                    String codeForNumFdbk = scanner.nextLine();
                    Course crsForNumFdbk = getCrsByCode(codeForNumFdbk);
                    if (crsForNumFdbk != null) {
                        System.out.print("enter num feedback(1-5): ");
                        int numFdbk = scanner.nextInt();
                        scanner.nextLine();
                        ta.giveNumFdbk(crsForNumFdbk, numFdbk);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 12:
                    System.out.print("coursecode: ");
                    String codeForGrade = scanner.nextLine();
                    Course crsForGrade = getCrsByCode(codeForGrade);
                    if (crsForGrade != null) {
                        ta.juniorGrades(crsForGrade);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 13:
                    System.out.print("student email: ");
                    String email = scanner.nextLine();
                    Student s = students.get(email);
                    if (s != null) {
                        System.out.print("coursecode: ");
                        String codeTogiveGrade = scanner.nextLine();
                        Course crsTogiveGrade = getCrsByCode(codeTogiveGrade);
                        if (crsTogiveGrade != null) {
                            System.out.print("assign grade: ");
                            String grade = scanner.nextLine();
                            ta.giveGrade(s, crsTogiveGrade, grade);
                        } else {
                            System.out.println("course not found.");
                        }
                    } else {
                        System.out.println("student not found.");
                    }
                    break;
                case 14:
                    System.out.println("logging out...");
                    return;
                default:
                    System.out.println("invalid option.");
            }
        }
    }

    private static void studentInterface(Student student, Scanner scanner) {
        while (true) {
            System.out.println("\nStudent mode:");
            System.out.println("1. View courses");
            System.out.println("2. Register for course");
            System.out.println("3. View registered courses");
            System.out.println("4. Drop course");
            System.out.println("5. View schedule");
            System.out.println("6. Track academic progress");
            System.out.println("7. Get completed courses");
            System.out.println("8. Submit complaint");
            System.out.println("9. View complaint status");
            System.out.println("10. Give text feedback");
            System.out.println("11. Give num feedback");
            System.out.println("12. Logout");
            System.out.print("enter: ");
            String choiceStr = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("invalid enter(1-12)");
                continue;
            }
            switch (choice) {
                case 1:
                    student.viewCrs();
                    break;
                case 2:
                    System.out.println("available courses:");
                    for (Course c : Main.catalog) {
                        System.out.println(c.getCrsCode() + ": " + c.getCrsTitle());
                    }
                    System.out.print("coursecode: ");
                    String crsCode = scanner.nextLine().toUpperCase();
                    Course crsToenorll = getCrsByCode(crsCode);
                    if (crsToenorll != null) {
                        try {
                            student.registerCrs(crsToenorll);
                        } catch (CourseFullException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 3:
                    student.viewEnrolledCourses();
                    break;
                case 4:
                    System.out.println("enrolled courses:");
                    for (Course c : student.getRegisteredCourses()) {
                        System.out.println(c.getCrsCode() + ": " + c.getCrsTitle());
                    }
                    System.out.print("coursecode to drop: ");
                    String codeToDrop = scanner.nextLine().toUpperCase();
                    Course crsToDrop = getCrsByCode(codeToDrop);
                    if (crsToDrop != null) {
                        try {
                            student.dropCrs(crsToDrop);
                        } catch (DropDeadlinePassedException e) {
                            System.out.println(e.getMessage());
                        }
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 5:
                    student.viewSched();
                    break;
                case 6:
                    student.acadProgress();
                    break;
                case 7:
                    student.completedCourses();
                    break;
                case 8:
                    System.out.print("complaint: ");
                    String detail = scanner.nextLine();
                    student.submitComplaint(detail);
                    break;
                case 9:
                    student.complaintStatus();
                    break;
                case 10:
                    System.out.print("coursecode: ");
                    String codeForTxtFdbk = scanner.nextLine();
                    Course crsForTxtFdbk = getCrsByCode(codeForTxtFdbk);
                    if (crsForTxtFdbk != null) {
                        System.out.print("text feedback: ");
                        String txtFdbk = scanner.nextLine();
                        student.giveTxtFdbk(crsForTxtFdbk, txtFdbk);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 11:
                    System.out.print("coursecode: ");
                    String codeForNumFdbk = scanner.nextLine();
                    Course crsForNumFdbk = getCrsByCode(codeForNumFdbk);
                    if (crsForNumFdbk != null) {
                        System.out.print("num feedback(1-5): ");
                        int numericFeedback = scanner.nextInt();
                        scanner.nextLine();
                        student.giveNumFdbk(crsForNumFdbk, numericFeedback);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 12:
                    System.out.println("logging out...");
                    return;
                default:
                    System.out.println("invalid option.");
            }
        }
    }
    private static void professorInterface(Professor professor, Scanner scanner) {
        while (true) {
            System.out.println("\nProfessor mode:");
            System.out.println("1. View taughtcourse");
            System.out.println("2. Update course detail");
            System.out.println("3. View enrolled students");
            System.out.println("4. View feedback");
            System.out.println("5. Logout");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    professor.viewCoursesTaught();
                    break;
                case 2:
                    System.out.print("coursecode: ");
                    String crsCode = scanner.nextLine();
                    Course crs = getCrsByCode(crsCode);
                    if (crs != null) {
                        System.out.print("new coursetitle: ");
                        String newTitle = scanner.nextLine();
                        System.out.print("enter credits: ");
                        int credit = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("enrollment limit: ");
                        int enrollLimit = scanner.nextInt();
                        professor.updateCrs(crs, newTitle, credit, enrollLimit);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 3:
                    professor.enrolledStudents();
                    break;
                case 4:
                    System.out.print("coursecode to view feedback: ");
                    String fCrsCode = scanner.nextLine();
                    Course fdbkCrs = getCrsByCode(fCrsCode);
                    if (fdbkCrs != null) {
                        professor.viewFeedback(fdbkCrs);
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 5:
                    System.out.println("logging out...");
                    return;
                default:
                    System.out.println("invalid option.");
            }
        }
    }


    private static void adminInterface(Administrator administrator, Scanner scanner) {
        while (true) {
            System.out.println("\nAdministrator Menu:");
            System.out.println("1. Manage course catalog");
            System.out.println("2. Manage student records");
            System.out.println("3. Assign prof to course");
            System.out.println("4. Handle complaint");
            System.out.println("5. Assign grade to student");
            System.out.println("6. View course catalog");
            System.out.println("7. Delete course");
            System.out.println("8. Set drop deadline for course");
            System.out.println("9. logout");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("course details to add:");
                    System.out.print("coursecode: ");
                    String crsCode = scanner.nextLine();
                    System.out.print("course title: ");
                    String crsTitle = scanner.nextLine();
                    System.out.print("credits: ");
                    int credit = scanner.nextInt();
                    scanner.nextLine();
                    Course newCourse = new Course(crsCode, crsTitle, null, credit, new ArrayList<>(), "TBA");
                    administrator.addCrs(catalog, newCourse);
                    break;
                case 2:
                    administrator.manageStudRec(new ArrayList<>(students.values()));
                    break;
                case 3:
                    System.out.print("professor email: ");
                    String email = scanner.nextLine();
                    Professor prof = professors.get(email);
                    if (prof != null) {
                        System.out.print("coursecode: ");
                        crsCode = scanner.nextLine();
                        Course course = getCrsByCode(crsCode);
                        if (course != null) {
                            administrator.assignProf(prof, course);
                        } else {
                            System.out.println("course not found.");
                        }
                    } else {
                        System.out.println("prof not found.");
                    }
                    break;
                case 4:
                    resolveComplaint(administrator, scanner);
                    break;
                case 5:
                    System.out.print("student email: ");
                    String sEmail = scanner.nextLine();
                    Student student = students.get(sEmail);
                    if (student != null) {
                        System.out.print("coursecode: ");
                        crsCode = scanner.nextLine();
                        Course crs = getCrsByCode(crsCode);
                        if (crs != null) {
                            System.out.print("enter grade: ");
                            String grade = scanner.nextLine();
                            administrator.giveGrade(student, crs, grade);
                        } else {
                            System.out.println("course not found.");
                        }
                    } else {
                        System.out.println("student not found.");
                    }
                    break;
                case 6:
                    System.out.println("course catalog:");
                    for (Course course : catalog) {
                        System.out.println(course.getCrsCode() + ": " + course.getCrsTitle() + " - " + course.getCredit() + " credits, Timings: " + course.getSched());
                    }
                    break;
                case 7:
                    System.out.print("coursecode to delete: ");
                    String codeToDelete = scanner.nextLine();
                    Course crsToDelete = getCrsByCode(codeToDelete);
                    if (crsToDelete != null) {
                        catalog.remove(crsToDelete);
                        System.out.println("course deleted: " + crsToDelete.getCrsTitle());
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 8:
                    System.out.print("coursecode: ");
                    String deadlineCrsCode = scanner.nextLine();
                    Course c = getCrsByCode(deadlineCrsCode);
                    if (c != null) {
                        System.out.print("Enter drop deadline (yyyy-MM-dd): ");
                        String date = scanner.nextLine();
                        try {
                            Date dropDeadline = new SimpleDateFormat("yyyy-MM-dd").parse(date);
                            administrator.dueDate(c, dropDeadline);
                        } catch (ParseException e) {
                            System.out.println("invalid date format use yyyy-MM-dd.");
                        }
                    } else {
                        System.out.println("course not found.");
                    }
                    break;
                case 9:
                    System.out.println("logging out...");
                    return;
                default:
                    System.out.println("invalid option.");
            }
        }
    }

    static Map<Integer, Complaint> complaints = new HashMap<>();
    private static void resolveComplaint(Administrator administrator, Scanner scanner) {
        System.out.println("Complaints:");
        for (Map.Entry<Integer, Complaint> entry : complaints.entrySet()) {
            System.out.println("Complaint ID: " + entry.getKey());
            System.out.println("Description: " + entry.getValue().getDetail());
            System.out.println("Resolution: " + entry.getValue().getsoln());
            System.out.println("------------");
        }

        System.out.print("complaint ID to resolve: ");
        int Id = scanner.nextInt();
        scanner.nextLine();

        Complaint cmplnt = complaints.get(Id);
        if (cmplnt != null) {
            System.out.print("resolution: ");
            String soln = scanner.nextLine();
            cmplnt.resolve(soln);
            System.out.println("Complaint resolved.");
        } else {
            System.out.println("complaint not found.");
        }
    }
}



















