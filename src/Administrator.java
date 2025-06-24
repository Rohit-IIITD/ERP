import java.util.*;

public class Administrator extends User {

    public Administrator(String email, String password, String name) {
        super(email, password, name);
    }

    public void addCrs(List<Course> catalog, Course newCrs) {
        catalog.add(newCrs);
        System.out.println("new course added: " + newCrs.getCrsTitle());
    }

    public void updateCrs(Course crs, String newTitle) {
        crs.setCrsTitle(newTitle);
        System.out.println("course updated: " + newTitle);
    }


    public void viewCatalog(List<Course> catalog) {
        System.out.println("catalog:");
        for (Course course : catalog) {
            System.out.println(course);
        }
    }
    public void manageStudRec(ArrayList<Student> students) {
        System.out.println("managing student records:");
        System.out.println("1. view student records");
        System.out.println("2. update student name");

        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        if (choice == 1) {
            for (Student student : students) {
                System.out.println("name: " + student.getName() + ", email: " + student.getEmail());
                System.out.println("courses: ");
                student.viewSched();
                student.acadProgress();
                System.out.println("------------");
            }
        } else if (choice == 2) {
            System.out.println("enter student email to update: ");
            String email = scanner.next();
            boolean found = false;
            for (Student student : students) {
                if (student.getEmail().equals(email)) {
                    found = true;
                    System.out.println("enter new name for student:");
                    String newName = scanner.next();
                    student.updateName(newName);
                    System.out.println("student name updated.");
                }
            }
            if (!found) {
                System.out.println("student not found.");
            }
        } else {
            System.out.println("invalid option.");
        }
    }

    public void assignProf(Professor prof, Course crs) {
        crs.setProf(prof);
        prof.manageCourse(crs);
        System.out.println("assigned " + prof.getName() + " to " + crs.getCrsTitle());
    }

    public void giveGrade(Student student, Course crs, String grade) {
        student.addCompletedCourse(crs, grade);
        System.out.println("grade " + grade + " assigned to " + student.getName() + " for " + crs.getCrsTitle());
    }

    public void dueDate(Course crs, Date dropDate) {
        crs.setduedate(dropDate);
        System.out.println("drop deadline set for " + crs.getCrsTitle() + " to " + dropDate);
    }

    @Override
    public void displayMenu() {
        System.out.println("Administrator menu:");
        System.out.println("1. Manage course catalog");
        System.out.println("2. Manage student records");
        System.out.println("3. Assign prof to course");
        System.out.println("4. Handle complaints");
        System.out.println("5. Assign grade to student");
        System.out.println("6. View course catalog");
        System.out.println("7. Delete course from catalog");
        System.out.println("8. logout");
    }
}