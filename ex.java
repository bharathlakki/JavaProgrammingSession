public class ex {
    public static void main(String[] args){
        A a = new A();
        B b= new B();
        C c = new C();
        a.start();
        b.start();
        c.start();
    }    
}
class A extends Thread{
    public void run(){
        for(int i=1;i<=0;i++){
            System.out.print("i is:"+i+",");
        }
        System.out.println("Exit From Thread A");
    }
}
class B extends Thread{
    public void run(){
        for(int j=1;j<=10;j++){
            System.out.print("j is:"+j+",");
        }
        System.out.println("Exit From Thread B");
    }
}
class C extends Thread{
    public void run(){
        for(int k=1,k<=10;k++){
            System.out.print("k is:"+k+",");
        }
        System.out.println("Exist From Thread C");
    }
}

