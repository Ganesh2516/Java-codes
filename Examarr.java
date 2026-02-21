public class Examarr {
    private String[] regularCourses;
    private String[] arrearCourses;


    public Examarr(String[] regularCourses, String[] arrearCourses) {
        this.regularCourses = regularCourses;
        this.arrearCourses = arrearCourses;
    }

   
    public void displayExamarrDetails() {
        System.out.println("Regular Courses:");
        for (String course : regularCourses) {
            System.out.println(course);
        }

        System.out.println("Arrear Courses:");
        for (String course : arrearCourses) {
            System.out.println(course);
        }
    }

    public static void main(String[] args) {
        
        String[] regularCourses = {"Maths", "Science", "English"};
        String[] arrearCourses = {"History", "Geography", "Economics"};
        Examarr exam = new Examarr(regularCourses, arrearCourses);
        exam.displayExamarrDetails();
    }
}