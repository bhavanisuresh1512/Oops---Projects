import java.util.Scanner;

interface Evaluatable {
    void evaluate();
}

class Course {
    protected String courseName;
    protected int duration;

    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }

    public void display() {
        System.out.println("Course Name: " + courseName);
        System.out.println("Duration: " + duration + " months");
    }
}

class ProgrammingCourse extends Course implements Evaluatable {

    private int practicalMarks;

    public ProgrammingCourse(String name, int duration, int marks) {
        super(name, duration);
        this.practicalMarks = marks;
    }

    public void evaluate() {
        display();
        System.out.println("Practical Marks: " + practicalMarks);

        if (practicalMarks >= 50)
            System.out.println("Result: Pass");
        else
            System.out.println("Result: Fail");
    }
}

class TheoryCourse extends Course implements Evaluatable {

    private int theoryMarks;

    public TheoryCourse(String name, int duration, int marks) {
        super(name, duration);
        this.theoryMarks = marks;
    }

    public void evaluate() {
        display();
        System.out.println("Theory Marks: " + theoryMarks);

        if (theoryMarks >= 40)
            System.out.println("Result: Pass");
        else
            System.out.println("Result: Fail");
    }
}

public class MiniApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of courses: ");
        int n = sc.nextInt();
        sc.nextLine();

        Evaluatable[] courses = new Evaluatable[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nCourse " + (i + 1));
            System.out.println("1. Programming Course");
            System.out.println("2. Theory Course");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Course Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Duration (months): ");
            int duration = sc.nextInt();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            if (choice == 1) {
                courses[i] = new ProgrammingCourse(name, duration, marks);
            } else {
                courses[i] = new TheoryCourse(name, duration, marks);
            }
        }

        System.out.println("\n--- Evaluation Results ---");

        for (int i = 0; i < n; i++) {
            System.out.println("\nCourse " + (i + 1));
            courses[i].evaluate();
        }

        sc.close();
    }
}