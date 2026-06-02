class Person {

    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void getRole() {
        System.out.println("Person in Hospital");
    }
}

class Doctor extends Person {

    private String specialization;

    public Doctor(String name, int age, String specialization) {
        super(name, age);
        this.specialization = specialization;
    }

    @Override
    public void getRole() {
        System.out.println("Role: Doctor");
        System.out.println("Specialization: " + specialization);
    }
}

class Patient extends Person {

    private String disease;

    public Patient(String name, int age, String disease) {
        super(name, age);
        this.disease = disease;
    }

    @Override
    public void getRole() {
        System.out.println("Role: Patient");
        System.out.println("Disease: " + disease);
    }
}

public class HospitalManagement {

    public static void main(String[] args) {

        Person d = new Doctor("Ravi", 45, "Cardiology");
        Person p = new Patient("Meena", 30, "Fever");

        System.out.println("--- Doctor Details ---");
        d.displayInfo();
        d.getRole();

        System.out.println("\n--- Patient Details ---");
        p.displayInfo(); 
        p.getRole();
    }
}