package day7;
public class ex2 {
    
}
abstract class Emp{
    String empid="E100";
    String empname="XYZ";
    private Method{
        void display(){
            System.out.println("Emp ID: "+empid+"\nEmp Name:"+empname);
        }
    }
}
class Manager extends Emp{}
class july8{
    public static void main(String[] args){
        Manager m= new Manager();
        m.display();
    }
}