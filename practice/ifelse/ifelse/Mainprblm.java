package practice.ifelse.ifelse;
import java.util.*;
public class Mainprblm {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter EmployeeId: ");
        int id=sc.nextInt();
        System.out.print("Enter EmployeeName: ");
        String name = sc.next();
        System.out.print("Enter Salary: ");
        double salary=sc.nextDouble();
        System.out.print("Enter HRA: ");
        int hra=sc.nextInt();
        System.out.print("Enter DA: ");
        int da = sc.nextInt();
        Employee em = new Employee();
        Salary em1  = new Salary();
        TotalSalary em2=new TotalSalary();
        em2.setEmployeeId(id);
        em2.setEmployeeName(name);
        em2.setbasicSalary(salary);
        em2.sethra(hra);
        em2.setda(da);
        em2.display();
    }
    
}
class Employee{
    private int EmployeeId;
    private String EmployeeName;
    private double EmployeeSalary;
    public void setEmployeeId(int EmployeeId){
        if(EmployeeId>0){
            this.EmployeeId=EmployeeId;
        }
    }
    public int getEmployeeId(){
        return EmployeeId;
    }
    public void setEmployeeName(String EmployeeName){
        this.EmployeeName=EmployeeName;
    }
    public String getEmployeeName(){
        return EmployeeName;
    }
    public void setEmployeeSalary(double EmployeeSalary){
        this.EmployeeSalary=EmployeeSalary;
    }
    public double getEmployeeSalary(){
        return EmployeeSalary;
    }
}
class Salary extends Employee{
    private double basicSalary;
    private int hra;
    private int  da;
    public void setbasicSalary(double basicSalary){
        if(basicSalary>0){
            this.basicSalary=basicSalary;
        }
    }
    public double getbasicSalary(){
        return basicSalary;
    }
    public void sethra(int hra){
        if(hra>0){
            this.hra=hra;
        }
    }
    public int gethra(){
        return hra;
    }
    public void setda(int da){
        if(da>0){
            this.da=da;
        }
    }
    public int getda(){
        return da;
    }
}
class TotalSalary extends Salary{
    void display() {
        double GrossSalary=getbasicSalary()+gethra()+getda();
        String Category;
        if(GrossSalary>=70000.0){
            Category="High";
        }else if(GrossSalary>=50000){
            Category="Medium";
        }else{
            Category="Low";
        }
        System.out.println("Employee Id : "+getEmployeeId());
        System.out.println("EmployeeName : "+getEmployeeName());
        System.out.println("Gross Salary : "+GrossSalary);
        System.out.println("Category : "+Category);
    }
}

