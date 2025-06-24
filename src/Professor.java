import java.util.*;

public class Professor extends User {
    private final ArrayList<Course> taughtCourses;

    public Professor(String email, String password, String name) {
        super(email, password, name);
        this.taughtCourses = new ArrayList<>();
    }

    public void updateCrs(Course crs, String newTitle, int credit, int enrollLimit) {
        crs.setCrsTitle(newTitle);
        crs.setCredit(credit);
        crs.setEnrollLimit(enrollLimit);
        System.out.println("course updated: " + newTitle);
    }


    public void enrolledStudents() {
        System.out.println("enrolled students:");
        for (Course course : coursesTaught()) {
            System.out.println("course: " + course.getCrsTitle());
            for (Student student : course.getEnrollStudent()) {
                System.out.println("name: " + student.getName() + " email: " + student.getEmail());
            }
        }
    }

    private List<Course> coursesTaught() {
        return taughtCourses;
    }
    public void viewCoursesTaught() {
        for (Course course : taughtCourses) {
            if (course.hasGradesAssigned()) {
                System.out.println("you taught: " + course.getCrsTitle());
            } else {
                System.out.println("you currently teaching: " + course.getCrsTitle());
            }
        }
    }

    public void manageCourse(Course crs){
        if (!taughtCourses.contains(crs)) {
            taughtCourses.add(crs);
            System.out.println("now managing course: " + crs.getCrsTitle());
        } else {
            System.out.println("course is already managed");
        }
    }

    public void viewFeedback(Course crs) {
        System.out.println("feedback for course: " + crs.getCrsTitle());
        System.out.println("text feedback:");
        for (Student student : crs.getEnrollStudent()) {
            String txtFdbk = crs.getTextFb(student);
            if (txtFdbk != null) {
                System.out.println("name: " + student.getName() + " email: " + student.getEmail() + " feedback: " + txtFdbk);
            }
        }
        System.out.println("num feedback:");
        for (Student student : crs.getEnrollStudent()) {
            Integer numFdbk = crs.getNumFb(student);
            if (numFdbk != null) {
                System.out.println("name: " + student.getName() + " email: " + student.getEmail() + " feedback: " + numFdbk);
            }
        }
    }

    public void displayMenu(){
        System.out.println("Professor Menu:");
        System.out.println("1. Manage course");
        System.out.println("2. View enrolled students");
        System.out.println("3. Assign grade");
        System.out.println("4. View feedback");
        System.out.println("5. Logout");
    }

}

