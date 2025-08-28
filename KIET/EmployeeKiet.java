/*package KIET;
public class EmployeeKiet{

    public String Emp_Name;
    private int Salary;
    protected int Emp_id;
    String Organisation;

    void employeeDetails(){
       System.out.println(("Details of Kiet Employees are:" + "\n"+Emp_id+" "+Emp_name + "\n"));

    }

public static void main(String[] args){
    EmployeeKiet ek=new EmployeeKiet();
    ek.Emp_Name="Shreya";
    ek.Emp_id=1;
    ek.Salary=200000;
    ek.Organisation="Kiet";
    ek.employeeDetails();
}   

}*/


package KIET;

public class EmployeeKiet {
    public String employee_name = "Shreya";      // public
    private int emp_id = 101;                    // private
    protected double salary = 55000.0;           // protected
    String organisation = "KIET Group";          // default (no modifier)

    public void display() {
        System.out.println("Public (Name): " + employee_name);
        System.out.println("Private (ID): " + emp_id);
        System.out.println("Protected (Salary): " + salary);
        System.out.println("Default (Organisation): " + organisation);
    }
}
