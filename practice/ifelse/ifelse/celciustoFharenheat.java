package practice.ifelse.ifelse;
import java.util.*;
public class celciustoFharenheat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the temperature value: ");
        double temperature = sc.nextDouble();
        System.out.print("Enter the unit to convert TO (C for Celsius, F for Fahrenheit): ");
        char targetUnit = sc.next().toUpperCase().charAt(0);
        if (targetUnit == 'F') {
            // Converts Celsius input to Fahrenheit
            double fahrenheit = (temperature * 1.8) + 32;
            System.out.printf("%.2f°C is equal to %.2f°F%n", temperature, fahrenheit);
        } else if (targetUnit == 'C') {
            // Converts Fahrenheit input to Celsius
            double celsius = (temperature - 32) / 1.8;
            System.out.printf("%.2f°F is equal to %.2f°C%n", temperature, celsius);
        } else {
            System.out.println("Invalid unit entered. Please enter 'C' or 'F'.");
        }

        sc.close();
    }
    
}
