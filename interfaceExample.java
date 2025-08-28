
interface Institute{
     void Register();//should be in abstract class
     void Infrastructure();
     void Student();
     void Staff();

     static void staticConcrete(){
        System.out.println("Static Concrete method inside interface");
     }
     default void defConcrete(){
        privateConcrete();
        System .out.println("Default concrete method inside interface");
     }
      private void privateConcrete(){

        System .out.println("Default concrete method inside interface");
     }

}

   // void medicalFacility(){//Concrete method
        //System.out.println("Medical facilities are optional");
    //}}

    class ABES implements Institute{
        public void Register(){
            System.out.println("KIET is registered with AKTU.");
        }
        public void Infrastructure(){
            System.out.println("KIET has digital classrooms amd labs.");
        }
        public void Student(){
            System.out.println("Admissions through counselling.");
        }
        public void Staff(){
            System.out.println("KIET has well trained staff.");
        }
        //public void medicalFacility(){
           // System.out.println("KIET has its own hospital inside campus.");

    }

public class interfaceExample{
     public static void main(String[] args) {
        Institute ii;
        ii=new ABES();
        ii.Register();
        ii.Infrastructure();
        ii.Student();
        ii.Staff();

        Institute.staticConcrete();
        ii.defConcrete();

    }  
}
