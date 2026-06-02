import java.util.Scanner;

interface CourseOperations {
    void getCourseDetails();
    void displayCourseDetails();
}

class Course implements CourseOperations {

    private int courseId;
    private String courseName;
    private String duration;
    private double fee;

    Scanner sc = new Scanner(System.in);

    public void getCourseDetails() {
        System.out.print("Enter Course ID: ");
        courseId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        courseName = sc.nextLine();

        System.out.print("Enter Course Duration: ");
        duration = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        fee = sc.nextDouble();
    }

    public void displayCourseDetails() {
        System.out.println("Course ID   : " + courseId);
        System.out.println("Course Name : " + courseName);
        System.out.println("Duration    : " + duration);
        System.out.println("Fee         : " + fee);
        System.out.println("--------------------------");
    }
}

public class CourseApp {  

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of courses: ");
        int n = sc.nextInt();

        CourseOperations[] courses = new CourseOperations[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter details for Course " + (i + 1));
            courses[i] = new Course();
            courses[i].getCourseDetails();
        }

        System.out.println("\n--- All Course Details ---\n");

        for (int i = 0; i < n; i++) {
            courses[i].displayCourseDetails();
        }

        sc.close();
    }
}