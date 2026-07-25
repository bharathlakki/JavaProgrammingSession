package day7;
import java.util.Scanner;
public class ex1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        product P[] = new product[5];
        for(int i=0;i<5;i++){
            P[i]=new product();
        }
        for(int i=0;i<5;i++){
            System.out.print("Enter Id: ");
            P[i].setproductId(sc.nextInt());
            sc.nextLine();
            System.out.print("Enter Product Name: ");
            P[i].setproductName(sc.next());
            System.out.print("Enter Price : ");
            P[i].setproductPrice(sc.nextDouble());
            System.out.print("Enter Quantity: ");
            P[i].setQuantity(sc.nextInt());
        }
        double TotalBill=0;
        System.out.print("\n------------------------------------------");
        for(int i=0;i<5;i++){
            double amount = P[i].Calculation();
            System.out.println("\n"+P[i].getproductId()+"\n"+P[i].getproductName()+"\n"+P[i].getproductPrice()+"\n"+P[i].getQuantity()+"\n"+amount);
            TotalBill+=amount;
        }
        System.out.print("\n------------------------------------------");
        double Discount=0;
        if(TotalBill>=5000){
            Discount=TotalBill*0.20;
        }
        else if(TotalBill>=3000){
            Discount=TotalBill*0.15;
        }
        else if(TotalBill>=1000){
            Discount=TotalBill*0.10;
        }
        double finalAmount=TotalBill - Discount;
        System.out.print("\n------------------------------------------");
        System.out.print("\nTotalBill: "+TotalBill);
        System.out.print("\nDiscount: "+Discount);
        System.out.println("\nTotal Amount: "+finalAmount);
          System.out.print("\n------------------------------------------");
    }
    
}
class product{
    private int productId;
    private String productName;
    private double productPrice;
    private int Quantity;
    public void setproductId(int productId){
        this.productId=productId;
    }
    public int getproductId(){
        return productId;
    }
    public void setproductName(String productName){
        this.productName=productName;
    }
    public String getproductName(){
        return productName;
    }
    public void setproductPrice(double productPrice){
        this.productPrice=productPrice;
    }
    public double getproductPrice(){
        return productPrice;
    }
    public void setQuantity(int Quantity){
        this.Quantity=Quantity;
    }
    public int getQuantity(){
        return Quantity;
    }

    public double Calculation(){
        return Quantity*productPrice;
    }

}