import java.util.*;

public class Course {
    private final String courseCode;
    private String courseTitle;
    private Professor professor;
    private int credits;
    private List<Course> prerequisites;
    private String schedule;
    private List<Student> enrolledStudents = new ArrayList<>();
    private int semester;
    private int enrollmentLimit;
    private String grade;
    private final Feedback<String> textFeedback;
    private final Feedback<Integer> numericFeedback;
    private Date dropDeadline;

    public Course(String courseCode, String courseTitle, Professor professor, int credits, List<Course> prerequisites, String schedule) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.professor = null;
        this.credits = credits;
        this.prerequisites = prerequisites;
        this.schedule = schedule;
        this.enrolledStudents = new ArrayList<>();
        this.semester = 1;
        this.enrollmentLimit = Integer.MAX_VALUE;
        this.grade = null;
        this.textFeedback = new Feedback<>();
        this.numericFeedback = new Feedback<>();
        this.dropDeadline = new Date();
    }

    public Date getduedate() {
        return dropDeadline;
    }

    public void setduedate(Date dropDeadline) {
        this.dropDeadline = dropDeadline;
    }

    public boolean isFull(){
        return enrolledStudents.size() >= enrollmentLimit;
    }

    public void setEnrollLimit(int limit) {
        this.enrollmentLimit = limit;
    }

    public void setCredit(int newCredits) {
        credits = newCredits;
    }

    public int getSem() {
        return semester;
    }

    public String getCrsTitle() {
        return courseTitle;
    }

    public void setCrsTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

    public String getCrsCode() {
        return courseCode;
    }

    public void setProf(Professor professor) {
        this.professor = professor;
    }

    public int getCredit() {
        return credits;
    }

    public String getSched() {
        return schedule;
    }

    public List<Student> getEnrollStudent() {
        return enrolledStudents;
    }

    public List<Course> getPrereq() {
        return prerequisites;
    }

    public void enrollStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    public boolean hasGradesAssigned() {
        return grade != null;
    }

    public void addTxtFb(Student student, String feedback) {
        textFeedback.addFeedback(student, feedback);
    }

    public void addNumFb(Student student, int feedback) {
        numericFeedback.addFeedback(student, feedback);
    }

    public String getTextFb(Student student){
        return textFeedback.get(student);
    }
    public Integer getNumFb(Student student){
        return numericFeedback.get(student);
    }

    @Override
    public String toString() {
        String professorName = (professor != null) ? professor.getName() : "No professor assigned";
        return "Course: " + courseTitle + " (" + courseCode + ") - Credits: " + credits +
                ", Schedule: " + schedule + ", Professor: " + professorName;
    }
}