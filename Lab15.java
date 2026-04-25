class A {
    class B {
    } // 👉 non-static inner class
}

class C extends A.B {

    C(A a) {
        a.super();
        // 🔥 VERY IMPORTANT
        // 👉 B is inner class → needs A instance
        // 👉 so we pass 'a' to connect C with A
    }
}

public class Lab15 {

    static void m() {

        try {
            System.out.println("Try");

            System.exit(0);
            // 🔥 program immediately terminates

            return; // ❌ never executes
        }

        finally {
            System.out.println("Finally");
            // ❌ WILL NOT EXECUTE بسبب System.exit
        }
    }

    public static void main(String[] args) {

        // m(); // ❌ currently not called

        A.B b = new A().new B();
        // 👉 normal inner class object creation

        A a = new A();

        C c = new C(a);
        // 👉 using constructor with a.super()
    }
}