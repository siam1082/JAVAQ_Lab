class A {
    static int i = 10;

    static {
        System.out.println("A:Static Block B1.");
    }

    {
        System.out.println("A:Normal Block B2.");
    }

    static {
        System.out.println("A:Static Block B3.");
    }

    static void m() {
        System.out.println("A:static m()");
    }
}

public class Lab09 {
    static {
        System.out.println("Lab09:Static Block.");
    }

    public static void main(String[] args) {

        System.out.println("Main starts");

        A a = new A();
        new A();

        System.out.println("A.i=" + A.i);
        System.out.println("A.i=" + A.i);

        A.m();

        System.out.println("Main ends");
    }
}

// object joto bar create hobe instance blocak toto bar 
// bus static block sudhu akbar 