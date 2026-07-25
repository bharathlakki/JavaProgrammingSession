package day10;

public class ex3 {
    public static void main(String[] args){
        String name="KLU";
        String pass="123";
        //if(name.equals("KLU") && pass.equals("123")){
        if(name.equalsIgnoreCase("klu") && pass.equalsIgnoreCase("123")){
            System.out.println("Login Successful");
        }else{
            System.out.println("User Invalid!");
        }
    }
    
}
