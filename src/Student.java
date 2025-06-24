import java.util.*;
import java.util.stream.Collectors;

public class Student extends User {
    private List<Course> registeredCourses = new ArrayList<>();
    private List<String> grades;
    private List<Complaint> complaints;
    private Map<Course, String> completedCourses = new HashMap<>();
    private int currentSemester = 1;
    private List<Course> enrolledCourses = new ArrayList<>();
    private Map<String, String> courseGrades = new HashMap<>();

    public Student(String email, String password, String name) {
        super(email, password, name);
        this.registeredCourses = new ArrayList<>();
        this.grades = new ArrayList<>();
        this.complaints = new ArrayList<>();
        this.completedCourses = new HashMap<>();
    }

    public void registerCrs(Course course) throws CourseFullException {
        int currSem = currSem();
        if (course.getSem() > currSem + 1) {
            System.out.println("you cannot register this course,complete required course.");
            return;
        }
        for (Course prereq : course.getPrereq()) {
            if (!completedCourses.containsKey(prereq)) {
                System.out.println("you have not completed prerequisites: " + prereq.getCrsTitle());
                return;
            }
        }
        int credits = maxCredit();
        if (credits + course.getCredit() > 20) {
            System.out.println("you cannot register this course as credit limit exceeded.");
            return;
        }
        if (course.isFull()) {
            throw new CourseFullException("course " + course.getCrsCode() + " is already full.");
        }
        if (!registeredCourses.contains(course)) {
            registeredCourses.add(course);
            course.enrollStudent(this);
            System.out.println("successfully registered for : " + course.getCrsTitle());
        } else {
            System.out.println("you already registered this course.");
        }
    }

    public int currSem() {
        int maxSem = 0;
        for (Course crs : completedCourses.keySet()) {
            if (crs.getSem() > maxSem) {
                maxSem = crs.getSem();
            }
        }
        return maxSem;
    }

    public int maxCredit() {
        int credit = 0;
        for (Course crs : registeredCourses) {
            credit += crs.getCredit();
        }
        return credit;
    }

    public void viewCrs() {
        System.out.println("available courses:");
        for (Course course : Main.catalog) {
            System.out.println(course);
        }
    }

    public void viewEnrolledCourses() {
        System.out.println("enrolled courses:");
        for (Course course : registeredCourses) {
            System.out.println(course);
        }
    }

    public void addCompletedCourse(Course crs, String grade) {
        enrolledCourses.add(crs);
        courseGrades.put(crs.getCrsCode(), grade);
        registeredCourses.remove(crs);
        completedCourses.put(crs, grade);

    }

    public void dropCrs(Course crs) throws DropDeadlinePassedException {
        Date currDate = new Date();
        if (currDate.after(crs.getduedate())) {
            throw new DropDeadlinePassedException("cannot drop the course. drop deadline passed.");
        }
        if (registeredCourses.contains(crs)) {
            registeredCourses.remove(crs);
            System.out.println("dropped course: " + crs.getCrsTitle());
        } else {
            System.out.println("you did not register this course.");
        }
    }

    public void viewSched() {
        System.out.println("your schedule:");
        for (Course course : registeredCourses) {
            System.out.println(course.getCrsTitle() + " - " + course.getSched());
        }
    }
    public void complaintStatus() {
        System.out.println("complaint status:");
        for (Map.Entry<Integer, Complaint> entry : Main.complaints.entrySet()) {
            Complaint complaint = entry.getValue();
            System.out.println("Complaint ID: " + complaint.getId());
            System.out.println("Description: " + complaint.getDetail());
            System.out.println("Status: " + complaint.getStatus());
            System.out.println("Resolution: " + complaint.getsoln());
            System.out.println("-------------------");
        }
    }

    public void acadProgress() {
        double maxPts = 0;
        int maxCredit = 0;

        for (int semester = 1; semester <= currentSemester; semester++) {
            System.out.println("academic progress for semester :");

            double semPts = 0;
            int semCredit = 0;

            for (Course c : getCoursesForSem(semester)) {
                String grade = completedCourses.get(c);
                System.out.println(c.getCrsCode() + " " + c.getCrsTitle() + " - Grade: " + grade);

                double gradePts = getGP(grade);
                semPts += gradePts * c.getCredit();
                semCredit += c.getCredit();
            }


            double sgpa = semCredit == 0 ? 0 : semPts / semCredit;
            System.out.println("SGPA for semester : " + sgpa);

            maxPts += semPts;
            maxCredit += semCredit;

            double cgpa = maxCredit == 0 ? 0 : maxPts / maxCredit;
            System.out.println("CGPA for semesters: " + cgpa);
            System.out.println();
        }
    }
    public double sgpa() {
        return gpa(completedCourses);
    }

    public double cgpa() {
        return gpa(completedCourses);
    }

    private double gpa(Map<Course, String> courses) {
        double maxPts = 0;
        int maxCredit = 0;
        for (Map.Entry<Course, String> entry : courses.entrySet()) {
            Course c = entry.getKey();
            String grade = entry.getValue();
            double gradePts = getGP(grade);
            maxPts += gradePts * c.getCredit();
            maxCredit += c.getCredit();
        }
        return maxCredit == 0 ? 0 : maxPts / maxCredit;
    }

    public double getGP(String grade) {
        switch (grade) {
            case "A+": return 10.0;
            case "A": return 9.0;
            case "B+": return 8.0;
            case "B": return 7.0;
            case "C+": return 6.0;
            case "C": return 5.0;
            case "D": return 4.0;
            case "F": return 0.0;
            default: return 0.0;
        }
    }
    private List<Course> getCoursesForSem(int semester) {
        List<Course> coursesForSem = new ArrayList<>();
        for (Course course : completedCourses.keySet()) {
            if (course.getSem() == semester) {
                coursesForSem.add(course);
            }
        }
        return coursesForSem;
    }
    public void completedCourses() {
        System.out.println("completed Courses:");
        for (Map.Entry<Course, String> entry : completedCourses.entrySet()) {
            System.out.println(entry.getKey().getCrsTitle() + " - grade: " + entry.getValue());
        }
    }

    public Map<Course, String> getCompletedCourses() {
        return completedCourses;
    }

    public void submitComplaint(String detail) {
        int Id = Main.complaints.size() + 1;
        Complaint complaint = new Complaint(Id, detail);
        Main.complaints.put(Id, complaint);
        System.out.println("complaint ID: " + Id);
    }
    public void updateName(String newName) {
        this.name = newName;
    }
    public Course[] getRegisteredCourses() {
        return registeredCourses.toArray(new Course[0]);
    }

    public void giveTxtFdbk(Course crs, String feedback) {
        if (completedCourses.containsKey(crs)) {
            crs.addTxtFb(this, feedback);
            System.out.println("text feedback added.");
        } else {
            System.out.println("you did not completed this course.");
        }
    }

    public void giveNumFdbk(Course crs, int feedback) {
        if (completedCourses.containsKey(crs)) {
            crs.addNumFb(this, feedback);
            System.out.println("nume feedback added.");
        } else {
            System.out.println("you did not completed this course.");
        }
    }

    public String getGradeForCourse(Course crs) {
        return completedCourses.get(crs);
    }

    public void setGradeForCourse(Course crs, String grade) {
        completedCourses.put(crs, grade);
    }



    @Override
    public void displayMenu() {
        System.out.println("Student Menu:");
        System.out.println("1. View available courses");
        System.out.println("2. Register for course");
        System.out.println("3. View schedule");
        System.out.println("4. Track academic progress");
        System.out.println("5. Drop course");
        System.out.println("6. Submit complaint");
        System.out.println("7. logout");
    }
}




