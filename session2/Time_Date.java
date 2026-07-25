package session2;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
public class Time_Date {
    public static void main(String[] args){
        LocalDate da = LocalDate.now();
        System.out.println("Current Date: "+ da);
        LocalTime curr = LocalTime.now();
        System.out.println("Current Time: "+curr);
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter DOB(dd-MM-yyyy HH-mm): ");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH-mm");
        LocalDateTime dt = LocalDateTime.parse(sc.nextLine(),formatter);
        System.out.println("Date of Birth: "+dt);
        Period age = Period.between(dt.toLocalDate(),da);
        System.out.println("Age: "+age.getYears()+" Years "+age.getMonths()+" Months "+age.getDays()+" Days");
        LocalDateTime dob = LocalDateTime.parse(sc.nextLine(), formatter);
        LocalDateTime currentDateTime = LocalDateTime.now();
        Duration duration = Duration.between(dob, currentDateTime);
        long daysLived = duration.toDays();
        long hoursLived = duration.toHours();
        long minutesLived = duration.toMinutes();
        long secondsLived = duration.getSeconds();
        System.out.println("Days Lived    : " + daysLived);
        System.out.println("Hours Lived   : " + hoursLived);
        System.out.println("Minutes Lived : " + minutesLived);
        System.out.println("Seconds Lived : " + secondsLived);
    }
}
