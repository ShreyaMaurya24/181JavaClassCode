public class methodcode {
    int id;
    String name;
    methodcode(int id,String name){
       this.id=id;
       this.name=name;
    }
    public void displayMethod(){
        System.out.println("Hello from display method");
        System.out.println("Details are: " +id+ " "+ name);
    }
    public static void main(String[] args) {
        methodcode m1=new methodcode(111,"Shreya");
        m1.displayMethod();
         }
}