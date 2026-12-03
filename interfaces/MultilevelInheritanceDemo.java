// Base class (Level 1)
class Person {
    protected String name;
    protected int age;

    // Constructor to initialize Person details
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayPersonDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Intermediate derived class (Level 2)
class Student extends Person {
    protected String studentId;
    protected String department;

    // Constructor using super() to initialize inherited Person fields
    public Student(String name, int age, String studentId, String department) {
        super(name, age);
        this.studentId = studentId;
        this.department = department;
    }

    public void displayStudentDetails() {
        super.displayPersonDetails();
        System.out.println("Student ID: " + studentId);
        System.out.println("Department: " + department);
    }
}

// Derived class (Level 3)
class ResearchStudent extends Student {
    private String researchTopic;
    private String guideName;

    // Constructor using super() to initialize inherited Student and Person fields
    public ResearchStudent(String name, int age, String studentId, String department,
                           String researchTopic, String guideName) {
        super(name, age, studentId, department);
        this.researchTopic = researchTopic;
        this.guideName = guideName;
    }

    public void displayResearchStudentDetails() {
        super.displayStudentDetails();
        System.out.println("Research Topic: " + researchTopic);
        System.out.println("Research Guide: " + guideName);
    }
}

// Main class to demonstrate multilevel inheritance
public class MultilevelInheritanceDemo {
    public static void main(String[] args) {
        ResearchStudent scholar = new ResearchStudent(
            "Ananya Hegde",
            26,
            "RS2026042",
            "Computer Science & Engineering",
            "Federated Learning for Edge IoT Devices",
            "Dr. Suresh Pai"
        );

        System.out.println("=== Research Student Profile ===");
        scholar.displayResearchStudentDetails();
    }
}