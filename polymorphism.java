// it allows us to perform single action in different ways.
// it allows you to define only once and have multiple implementation
// two type 
//compile time --- stratic or early bidiing---overloading
// run time---- dynamic or late binding-----

class EmployeePoly{
    String Emp_name;
    void details(){
        System.out.println("Name: "+Emp_name);
    }
    //method overloading
    void details(int salary){
        System.out.println("Salary: "+salary);
        
        }
        void details (String company){
            System.out.println("Institute name: "+company);
        }
}

class Faculty extends EmployeePoly{
    //run time ploymorphism
    void details(){
        super.details();//super call method define function call super class
        System.out.println("Welcome Faculties: ");

    }
}
public class polymorphism{
    public static void main(String[] args) {
        //EmployeePoly ep=new EmployeePoly();
        //ep.Emp_name="Shreya";
        //ep.details();
        //ep.details(100000);
        //ep.details("kiet");

        //method overriding
        Faculty f=new Faculty();
        f.Emp_name="Krishna";
        f.details();
    }
}
// method overriding
