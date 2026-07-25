package day13;
import java.util.*;
public class ex {
    class A{
        void display(){

        }
    }
    class B{
        void display(){

        }
    }
    class C extends A,B{
        void display(){
        }
        display();
    }
}
//To avoid this Confusion java doesn't Support Multiple Inheritance

//The Existing class is called base,super,parent
//The mew class is called sub,derived,child


class Manager{
    String dept;
    public Manager(String enum,String ename);
    void man Records(){
        System.out.println("Dept: "+dept);
    }
}
class Main{
    public static void main(String args[]){
        Manager m = new Manager("E001","Ajay","It");
        m.empRecords();
        m.ManRecords();
    }
}



class Project extends Manager{
    public Project(String pName,String eno,String ename,String dept){
        super(eno,ename,dept);
        System.out.println("Project Name : "+pName);
    }
}
class Main{
    public static void(String args[]){
        Project p = new Project("E001","Ajay","IT","Airline Reservation");
        p.emoRecords();
        p.eanRecord();
    }
}


//Hierarchial Inheritance
class Project extends Emp{
    String pName;
    public Project(String eno,String enamek,String pName){
        super(eno,ename);
        this.pName=pName;
    }
    void projectRecords(){
        System.out.println("Project Name: "+pName);
    }
}
class Main{
    public static void main(String args[]){
        Manager m = new Manager("E002","XYZ","IT");
        m.empRecords();
        m.manRecords();
    }
}

//Hybrid Inheritance

//Combination of any Two Types of Inheritance.

