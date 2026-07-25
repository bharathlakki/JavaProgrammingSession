class A {
    int def1;
    private int pri1;
    protected int pro1;
    public int pub1;
    void displayA() {
        System.out.println("\nFrom Class A:");
        System.out.println("Default   : " + def1);
        System.out.println("Private   : " + pri1);
        System.out.println("Protected : " + pro1);
        System.out.println("Public    : " + pub1);
    }
}
class B extends A {
    void displayB() {
        System.out.println("\nFrom Class B:");
        System.out.println("Default   : " + def1);
        System.out.println("Protected : " + pro1);
        System.out.println("Public    : " + pub1);
    }
}
class C {
    void displayC() {
        A obj = new A();
        System.out.println("\nFrom Class C:");
        System.out.println("Default   : " + obj.def1);
        System.out.println("Protected : " + obj.pro1);
        System.out.println("Public    : " + obj.pub1);
    }
}
class D {
    int def2;
    private int pri2;
    protected int pro2;
    public int pub2;
}
class E extends D {
    void displayE() {
        System.out.println("\nFrom Class E:");
        System.out.println("Default   : " + def2);
        System.out.println("Protected : " + pro2);
        System.out.println("Public    : " + pub2);
    }
}
class F {
    void displayF() {
        D obj = new D();
        System.out.println("\nFrom Class F:");
        System.out.println("Default   : " + obj.def2);
        System.out.println("Protected : " + obj.pro2);
        System.out.println("Public    : " + obj.pub2);
    }
}
public class ex2 {
    public static void main(String[] args) {
        A a = new A();
        a.displayA();
        B b = new B();
        b.displayB();
        C c = new C();
        c.displayC();
        E e = new E();
        e.displayE();
        F f = new F();
        f.displayF();
    }
}