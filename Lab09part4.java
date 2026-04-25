class A {
    int i; // instance variable → default 0
    static int j; // static variable → default 0

    // 🔹 Non-static inner class
    class B {

        void m() {
            System.out.println("B.m()" + i);
            // ✔ can access outer class instance variable

            System.out.println("B.m()" + j);
            // ✔ can access static variable
        }

        static void m2() {
            System.out.println("B.m(i)" + j);
            // ✔ static method → can use static variable

            // System.out.println(i);
            // ❌ ERROR: cannot use instance variable in static context
        }
    }

    void m() {
        B.m2(); // ✔ call static method of inner class

        B b = new B(); // ✔ inner class object → uses current A object (this)
        b.m(); // prints i and j
    }

    // 🔹 Static nested class
    static class C {

        void m() {
            System.out.println("C.m()" + j);
            // ✔ can access static variable

            // System.out.println(i);
            // ❌ ERROR: cannot access instance variable (no outer object)
        }

        static void m2() {
            System.out.println("C.m(i)" + j);
            // ✔ static context → only static variable allowed
        }
    }

    void m2() {
        C.m2(); // 👉 Step 1 → prints C.m(i)0

        C c = new C(); // 👉 Step 2 → create static nested class object
        c.m(); // 👉 Step 3 → prints C.m()0
    }
}

// class B {} // ❌ unrelated class (would conflict if used)

public class Lab09part4 {
    public static void main(String[] args) {

        A a = new A();
        // 👉 object created (no output)

        // B b;
        // ❌ ERROR: B is not top-level class

        // A.B b = new B();
        // ❌ ERROR: B is not directly accessible like this

        // A.B b = new A.B();
        // ❌ ERROR: inner class needs outer object

        // A.B b = new a.B();
        // ❌ ERROR: wrong syntax

        // A.B.m2();
        // ❌ not recommended (inner static method call confusion)

        // A.B b = a.new B();
        // ✔ correct way to create inner class object
        // b.m();

        a.m2();
        /*
         * 👉 Flow:
         * C.m2() → prints: C.m(i)0
         * new C() → object created
         * c.m() → prints: C.m()0
         */

        // C c;
        // ❌ ERROR: C not directly visible

        A.C.m2();
        // 👉 static call → prints: C.m(i)0

        A.C c;
        // 👉 reference of static nested class

        // c = a.new C();
        // ❌ ERROR: static class does not need outer object

        // c = A.new C();
        // ❌ invalid syntax

        c = new A.C();
        // ✔ correct → static nested class object

        c.m();
        // 👉 prints: C.m()0
    }
}