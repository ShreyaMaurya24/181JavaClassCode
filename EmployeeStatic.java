public class EmployeeStatic{
    int Emp_id;
    static String Organisation;
    


    void details(){ 
         System.out.println("Details are: ");
         System.out.println("ID: "+Emp_id+"\n"+"Organisation is: "+Organisation);
    }
         public static void main(String[] args){
            EmployeeStatic.Organisation="Kiet";
            EmployeeStatic es=new EmployeeStatic();
            es.Emp_id=101;
            es.details();    


      }


}