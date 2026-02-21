public class Examination {
    private String[] regularCourses;
    private String[] arrearCourses;

    public Examination(String[] regularCourses) {
        this.regularCourses = regularCourses;
        this.arrearCourses = new String[0];
    }


    public Examination(String[] regularCourses, String[] arrearCourses) {
        this.regularCourses = regularCourses;
        this.arrearCourses = arrearCourses;
    }

    public void displayExaminationDetails() {
        System.out.println("Regular Courses:");
        for (String course : regularCourses) {
            System.out.println(course);
        }

        if (arrearCourses.length > 0) {
            System.out.println("Arrear Courses:");
            for (String course : arrearCourses) {
                System.out.println(course);
            }
        }
    }

    public static void main(String[] args) {
        String[] regularCourses1 = {"Maths", "Science", "English"};
        Examination exam1 = new Examination(regularCourses1);
        exam1.displayExaminationDetails();

        System.out.println(); 
        String[] regularCourses2 = {"Maths", "Science", "English"};
        String[] arrearCourses2 = {"History", "Geography", "Economics"};
        Examination exam2 = new Examination(regularCourses2, arrearCourses2);
        exam2.displayExaminationDetails();
    }
}