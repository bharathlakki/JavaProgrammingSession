package day10;
public class ex1 {
    public static void main(String[] args){
        String ename="K Dheerajkumar";
        String Company="ZoHo";
        String dept="JAVA  DEVELOPER";
        String email="Dheerajkoneti2412@gmail.com";
        String msg="Welcome Onboard";
        String filename="Resume.pdf";
        String de="   JAVA DEVELOPER";
        //to find Length
        System.out.println("Length of name:"+  ename.length());
        //trim is udes to remove Space before and after a sentence it allows only one space in between words.
        System.out.println("befor Trim: "+de+"\nAfter Removing Spaces: "+  de.trim());
        // TOUppercase - TO convert all in Capital Letters
        System.out.println("Name in Capital: "+ename.toUpperCase());
        //To LowerCase - To Convert all in Lower Case
        System.out.println("Dept in Small:"+dept.toLowerCase());
        //CharAt()-it is used to check the single Character
        System.out.println("Dept in Small: " + ename.charAt(3));
        //SubString
        System.out.println("SubStringI:"+email.substring(3));
        //SubString
        System.out.println("SubStringII:"+email.substring(3,7));//7 - count from First Character
        //Contains
        System.out.println("Contains:"+msg.contains("Java"));
        //StartsWiths
        System.out.println("Department:"+dept.startsWith("Ja"));
        //EndsWith
        System.out.println("Department:"+dept.endsWith("er"));
        
        //compareTo
        System.out.println("Compare To:"+"Natendra".compareTo("Surendra"));
        //CompareToignoreCase
        System.out.println("Compare To:"+"Natendra".compareToIgnoreCase("Surendra"));
        //replae
        System.out.println("Original: "+email+" After replace:"+email.replace("Dheerajkoneti2412@gmail.com","Dheerajkoneti@gmail.com"));
        //replaceAll
        String ip="http://127.0.0.1.500/";
        System.out.println("Original:"+ip+" after Replace all: "+ip.replaceAll("/","-"));
        //indexof
        System.out.println("Index Of:"+email.indexOf("@"));
        //lastindexof
        System.out.println("Index Of:"+ename.lastIndexOf("a"));   
        //concatinate
        System.out.println("Concat:"+ename.concat(" "+dept));
        //split
        String arr[] =msg.split(" ");
        for(String s:arr){
            System.out.println(s);
        } 
        //join
        String Address= String.join("KLU\n","Computer Science","Batch2");
        System.out.println(Address);
        //toCharArray
        char c[]=Company.toCharArray();
        for(char c1:c){
            System.out.print(c1+"-");
        }
        // Repeat
        System.out.println("Repeat: " + "KLU".repeat(5));

        // StringBuilder
        StringBuilder sb1 = new StringBuilder("Java is easy");

        System.out.println("Original StringBuilder: " + sb1);

        // Insert
        sb1.insert(5, "Programming ");
        System.out.println("After insert: " + sb1);

        // Remove one character
        sb1.deleteCharAt(7);
        System.out.println("After remove: " + sb1);

        // Remove another character
        sb1.deleteCharAt(7);
        System.out.println("After remove: " + sb1);

        // Append
        sb1.append(" James Gosling").append(" 1995");
        System.out.println("After append: " + sb1);

        // Reverse
        sb1.reverse();
        System.out.println("After reverse: " + sb1);
    }
}
