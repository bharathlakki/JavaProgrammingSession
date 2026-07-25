package session2;
import java.util.Scanner;
public class Switch {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Month: ");
        String a = sc.nextLine();
        switch(a){
            case "January":
            case "March":
            case "Febuary":
                System.out.print("Spring");
                break;
            case "May":
            case "April":
            case "June":
                System.out.print("Summer");
                break;
            case "July":
            case "August":
            case "September":
                System.out.print("Rainy");
                break;
            case "November":
            case "October":
            case "December":
                System.out.println("Winter");
            break;
            default:
                System.out.println("Given month is not Valid: "+a);
            break;
        }
    }
}



