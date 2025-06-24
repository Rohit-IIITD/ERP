public class TA extends Student {
    public TA(String email, String password, String name) {
        super(email, password, name);
        sem1Complt();
    }

    private void sem1Complt() {
        for (Course crs : Main.catalog) {
            if (crs.getCrsCode().matches("CS10[1-5]")) {
                this.getCompletedCourses().put(crs, "A");
            }
        }
    }

    public void juniorGrades(Course crs) {
        System.out.println("grades for course: " + crs.getCrsTitle());
        for (Student student : crs.getEnrollStudent()) {
            String grade = student.getGradeForCourse(crs);
            System.out.println("name: " + student.getName() + " email: " + student.getEmail() + " grade: " + grade);
        }
    }

    public void giveGrade(Student student, Course crs, String grade) {
        if (crs.getEnrollStudent().contains(student)) {
            student.setGradeForCourse(crs, grade);
            System.out.println("grade assigned: " + grade + " to: " + student.getName());
        } else {
            System.out.println("student not enrolled in the course.");
        }
    }

    @Override
    public void registerCrs(Course crs) {
        String courseCode = crs.getCrsCode();

        if (courseCode.matches("CS20[1-5]")) {
            try {
                super.registerCrs(crs);
            } catch (CourseFullException e) {
                throw new RuntimeException(e);
            }
        } else if (courseCode.matches("CS30[1-5]")) {
            boolean completedcourses = true;
            for (int i = 201; i <= 205; i++) {
                String initialCourseCode = "CS" + i;
                boolean courseCompleted = this.getCompletedCourses().keySet().stream()
                        .anyMatch(c -> c.getCrsCode().equals(initialCourseCode));
                if (!courseCompleted) {
                    completedcourses = false;
                    break;
                }
            }

            if (completedcourses) {
                try {
                    super.registerCrs(crs);
                } catch (CourseFullException e) {
                    throw new RuntimeException(e);
                }
            } else {
                System.out.println("TA has to complete CS201-CS205 before registering for CS301-CS305.");
            }
        } else {
            System.out.println("TA can only register for CS201-CS205 and CS301-CS305.");
        }
    }
}