
public class Exam {
    private String[] regularCourses;

 
    public Exam(String[] regularCourses) {
        this.regularCourses = regularCourses;
    }


    public void displayExamDetails() {
        System.out.println("Regular Courses:");
        for (String course : regularCourses) {
            System.out.println(course);
        }
    }

    public static void main(String[] args) {
   
        String[] regularCourses = {"Maths", "Science", "English"};
        Exam exam = new Exam(regularCourses);
        exam.displayExamDetails();
    }
}
