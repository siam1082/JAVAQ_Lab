class A {
    int i = 10;

    void m() {
        System.out.println("A.m:" + i);
        // 👉 prints A.i
    }

    void m(String s) {
        System.out.println("A.m(s)");
    }
}

class B extends A {
    int j = 20;
    int i = 30; // 👉 hides A.i

    void m(int k) {
        System.out.println("B.m(k):" + i);
        // 👉 uses B.i = 30
    }

    void m() {
        int i = 50; // 👉 local variable

        System.out.println("B.m():" + i);
        // 👉 local i = 50

        System.out.println("B.m():" + super.i);
        // 👉 A.i = 10

        System.out.println("B.m():" + this.i);
        // 👉 B.i = 30

        // super.m(); // 👉 would call A.m()
    }
}

public class Lab10_part4 {
    public static void main(String[] args) {

        // A a = new A(); a.m();

        // B b = new B();
        // b.m(); // B.m()
        // b.m(0); // B.m(int)
        // b.m("A"); // A.m(String)

        A a2 = new B();
        a2.m();
        // 👉 method overriding → B.m() runs

        // a2.m(0);
        // ❌ ERROR: reference type A → no m(int)

        // b.super.m(); ❌ invalid
        // a.super.m(); ❌ invalid
        // a2.super.m(); ❌ invalid
    }
}