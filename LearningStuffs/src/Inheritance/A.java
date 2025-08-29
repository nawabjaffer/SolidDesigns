package Inheritance;

class B {
    protected int d= 1;
    protected int d1= 2;

    protected void display() {
        System.out.println("= "+d);
    }
    protected void display1() {
        System.out.println("= "+d1);
    }

    protected static void displayS() {
        System.out.println("static Method B");
    }

}

class C extends B {
    protected int d= 4;
    protected int d1= 5;

    protected void display() {
        System.out.println("= "+d);
    }
    protected void display1() {
        System.out.println("= "+d1);
    }

    protected static void displayS() {
        System.out.println("static Method C");
    }

}


public class A {

    public static void main(String[] args) {
        B b = new C();
        System.out.println(b.d);
        System.out.println(b.d1);
        b.display();
        b.display1();
        b.displayS();

    }
}
