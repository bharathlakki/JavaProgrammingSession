package day13;
import java.util.Scanner;
public class ex1 {
    
}
class Manager extends Emp{
    String dept;
    Public Manager(String eno,String ename,String dept){
        super(eno,ename);
        this.dept=dept;
        this("Maduri");
    }
    public Manager(String Loc){
        super(" "," ");
        System.out.println("Location:"+Loc);
    }

    void manRecords(){
        System.out.println("Departmanet:"+dept);
    }
}
class Main{
    public static void main(String args[]){
        Manager m = new Manager();
        
    }
}
