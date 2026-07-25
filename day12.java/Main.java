package day12.java;

class poly {

    static void meth() {
        System.out.println("From default method");
    }

    static void meth(String Ename) {
        System.out.println("From single parameter method: " + Ename);
    }

    static void meth(int eno, int sal) {
        System.out.println("From Two parameter method: Eno-" + eno + " Sal-" + sal);
    }

    static void meth(float inc, float hra) {
        System.out.println("From Two parameter method: Inc-" + inc + " HRA-" + hra);
    }
}

public class Main {

    public static void main(String[] args) {

        poly.meth();
        poly.meth("Ramya");
        poly.meth(1001, 250000);
        poly.meth(12.5F, 15.3F);

    }
}