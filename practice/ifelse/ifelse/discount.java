package practice.ifelse.ifelse;
import java.util.*;
public class discount {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of Items to Buy: ");
        int n=sc.nextInt();
        int Total_amount;
        int ord[] = new int[n];
        for(int i=0;i<n;i++){
            ord[i]=sc.nextInt();
        }


    }
}
class product{
    private int product_id;
    private String product_name;
    private long Product_price;
    public void setproduct_id(int product_id){
        if(product_id>0){
            this.product_id=product_id;
        }
    }
    public int getproduct_id(){
        return product_id;
    }
    public void setproduct_name(String product_name){
        this.product_name=product_name;
    }
    public String getproduct_name(){
        return product_name;
    }
    public void setproduct_price(int Product_price){
        if(Product_price>0){
            this.Product_price=Product_price;
        }
    }
    public int getProduct_price(){
        return Product_price;
    }
    public void Total_amount(double amount){
        amount=amount+Product_price;
        System.out.println("The Total amount is: "+amount);
    }
}
