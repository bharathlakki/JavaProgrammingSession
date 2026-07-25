public class ex1 {
    public static void main(String[] args){
        Emp em = new Emp();
        em.Emp("XYZ");
    }
}
class Emp{
    public void Emp(){
        System.out.println("From default constructor");
    }
    public void Emp(String Ename){
        System.out.println("From parameterized Constructor"+Enmae);
    }
}


//
class emp{
    public void emp() {
        this("Charan Sai");
        System.out.println("welcome to the ABC Solution");
    }
    public void Emp(String Ename) {
        System.out.println("HI.."+Ename+", You] are appointed");
        this("IT",200000);
        
    }
    public  void Emp(String dept,int salary)
    {
        System.out.println("Department: "+ dept+"\nyour basic salary is:"+ salary);
    }

}