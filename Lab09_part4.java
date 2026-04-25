class A {
    int i;
    static int j;

    // 🔹 Inner class (non-static)
    class B {
        void m() {
            System.out.println("B.m()" + i); // can access instance
            System.out.println("B.m()" + j); // can access static
        }

        static void m2() {
            System.out.println("B.m(i)" + j);
            // ❌ cannot use i here (non-static)
        }
    }

    void m() {
        B.m2();
        B b = new B();
        b.m();
    }

    // 🔹 Static nested class
    static class C {
        void m() {
            System.out.println("C.m()" + j);
            // ❌ cannot use i
        }

        static void m2() {
            System.out.println("C.m(i)" + j);
        }
    }

    void m2() {
        C.m2();
        C c = new C();
        c.m();
    }
}

public class Lab09_part4 {
    public static void main(String[] args) {

        A a = new A();

        // a.m(); // (not called)

        a.m2(); // 👈 runs

        A.C.m2(); // 👈 static call

        A.C c;
        c = new A.C();
        c.m();
    }
}