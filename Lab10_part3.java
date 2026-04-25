class A {
    A() {
        System.out.println("A()");
    }

    {
        System.out.println("B1");
    }
    // 👉 Instance block of A (runs before A constructor)
}

class B extends A {
    int j = 20;

    {
        System.out.println("B2");
    }
    // 👉 Instance block of B

    B() {
        int k = 100;
        k++;

        System.out.println("Before Super");

        super();
        // 👉 calls A constructor (must be first logically)

        System.out.println("B()");
    }
}

class C extends B {
    C() {
        System.out.println("C()");
    }
}

public class Lab10_part3 {
    public static void main(String[] args) {
        System.out.println("Main Start");

        // new A();
        // new B();

        new C(); // 👈 main focus
    }
}
