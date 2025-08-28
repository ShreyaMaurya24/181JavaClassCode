// showing only essential features of object and hiding the background implementation details
// it focuses on what an object does , not on how  it does it
// two ways to achieve abstraction in java
   //1. Abstraction class  it canot be instantiated.two methods (i). abstract method(with a body)//// (ii).non-abstract method(without a body)
  //2. interfaces it was like a class,we use a key interface
//normal class me abstract method nhi ho sakte
abstract class College{
    abstract void Register();//should be in abstract class
    abstract void Infrastructure();
    abstract void Student();
    abstract void Staff();
    void medicalFacility(){//Concrete method
        System.out.println("Medical facilities are optional");
    }
}
    class KIIET extends College{
        void Register(){
            System.out.println("KIET is registered with AKTU.");
        }
        void Infrastructure(){
            System.out.println("KIET has digital classrooms amd labs.");
        }
        void Student(){
            System.out.println("Admissions through counselling.");
        }
        void Staff(){
            System.out.println("KIET has well trained staff.");
        }
        void medicalFacility(){
            System.out.println("KIET has its own hospital inside campus.");
        }
    }

public class AbstractExample {
    public static void main(String[] args) {
        College clg;
        clg=new KIIET();
        clg.Register();
        clg.Infrastructure();
        clg.Student();
        clg.Staff();
        clg.medicalFacility();

    }
}
// in abstract we use abstract class but in interface we use only interface.
// iinterface 