package session2;

public class empopp {
    public static void main(String[] args){
        Emp em = new Emp();
        em.setEmpId(01);
        em.setEmpname("Koneti Dheerajkumar");
        em.setEmpSalary(55000);
        System.out.println("EmpId: "+em.getEmpId()+"EmpName: "+em.getEmpname()+"EmpSalary: "+em.getEmpSalary());
        em.IncreaseSalary(5000);
    }
}
class Emp{
    private int EmpId;
    private String Empname;
    private int EmpSalary;
    public void setEmpId(int EmpId){
        if(EmpId>=1){
            this.EmpId=EmpId;
        }
    }
    public int getEmpId(){
        return EmpId;
    }
    public void setEmpname(String Empname){
        this.Empname=Empname;
    }
    public String getEmpname(){
        return Empname;
    }
    public void setEmpSalary(int EmpSalary){
        this.EmpSalary=EmpSalary;
    }
    public int getEmpSalary(){
        return EmpSalary;
    }
    public void IncreaseSalary(int Increase){
        EmpSalary=EmpSalary+Increase;
        System.out.println("Increased Salary: "+EmpSalary);
    }
}
