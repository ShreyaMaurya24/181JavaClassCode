// Main class
public class Inheritance {

    // Parent class
    class Employee {
        int id;
        String name;

        Employee(int id, String name) {
            this.id = id;
            this.name = name;
        }

        void display() {
            System.out.println("Employee Name: " + name + " , ID: " + id);
        }
    }

    // Child class (inherits Employee)
    class Faculty extends Employee {
        String subject;
        String dept;

        Faculty(int id, String name, String subject, String dept) {
            super(id, name);  // calling parent constructor
            this.subject = subject;
            this.dept = dept;
        }

        // Overriding display method
        @Override
        void display() {
            super.display(); // call Employee display
            System.out.println("Department: " + dept + " | Subject: " + subject);
        }
    }

    // main method
    public static void main(String[] args) {
        // Since Employee & Faculty are inner classes, create an object of outer class first
        Inheritance outer = new Inheritance();

        // Creating Faculty object
        Faculty f1 = outer.new Faculty(101, "Shreya", "Mathmatics", "ComputerScience");
        Faculty f2 = outer.new Faculty(102, "Gupta", "Java Programming", "Computer Science");

        // Display info
        f1.display();
        f2.display();
    }
}
