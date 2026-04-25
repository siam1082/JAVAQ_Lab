class A {

    static {
        System.out.println("Static Block A1");
    }

    {
        System.out.println("Instance Block A2");
    }

    A() {
        System.out.println("Constructor A()");
    }

    static {
        System.out.println("Static Block A3");
    }
}

public class Test {
    static {
        System.out.println("Static Block Test");
    }
    { System.out.println("siam");
    }
    public static void main(String[] args) {

        System.out.println("Main Start");
        new Test();

        new A();
        new A();

        System.out.println("Main End");
    }
}