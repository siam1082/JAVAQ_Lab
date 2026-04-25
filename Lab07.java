class A {
    int i;

    void m() {
        System.out.println(i);
    }

    void m2(int i) {
        // System.out.println(i); // local variable
        System.out.println(this.i); // instance variable
    }

    // Default constructor
    A() {
        System.out.println("A const.");
    }

    // Parameterized constructor
    A(int i) {
        this.i = i;
        System.out.println("A const. " + i);
    }
}

class B {
    int i;
}

public class Lab07 {
    public static void main(String[] args) {

        System.out.println("Lab07.main");

        // 🔹 Object creation
        A a = new A();
        A a2 = new A();

        // 🔹 Instance variable test
        // A.i = 50; // ❌ ERROR (non-static)

        a.i = 10;
        a2.i = 20;
        System.out.println(a.i + " " + a2.i);

        // 🔹 Independent objects
        a.i += 5;
        System.out.println(a.i + " " + a2.i);

        // 🔹 Reference change
        a = a2;
        a.i += 5;
        System.out.println(a.i + " " + a2.i);

        // 🔹 Method calls
        a.m();
        a2.m();

        a.m2(50);
        a2.m2(60);

        // 🔹 Only declaration (no constructor call)
        A a3;

        // 🔹 Anonymous objects
        new A();
        new A();
        new A();

        // 🔹 Parameterized constructor
        new A(50);
        new A(60);

        // 🔹 Type compatibility tests

        // A a4 = new B(); // ❌ ERROR (no inheritance)

        A a4 = new A();

        // B b = a4; // ❌ ERROR

        a4 = null;

        // B b2 = a4; // ❌ ERROR

        // 🔹 Printing object
        System.out.println(a4);
    }
}