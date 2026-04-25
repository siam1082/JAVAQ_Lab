interface A {
    void m(); // 👉 public abstract

    interface R {
        void m(); // 👉 another m()
    }
}

interface B {
    void m2();
}

interface C {
    void m();
}

// 🔹 Class implementing multiple interfaces
class W implements A, B, C, A.R {

    public void m() {
        System.out.println("m()");
        // ✔ One method implements:
        // A.m(), C.m(), A.R.m()
    }

    public void m2() {
        System.out.println("m2()");
    }
}

// 🔹 Interface extending interface
interface D extends A {
    void m3();
}

class X implements D {

    public void m() {
        System.out.println("m()");
        // ✔ from A
    }

    public void m3() {
        System.out.println("m3()");
    }
}

// 🔹 Multiple inheritance of interfaces
interface E extends B, C {
    void m3();
}

class Y implements E {

    public void m() {
    } // ✔ from C

    public void m2() {
    } // ✔ from B

    public void m3() {
    } // ✔ from E
}

public class Lab12__part3 {
    public static void main(String[] args) {

        A a = new W();
        a.m();
        // 👉 calls W.m()

        C c = new W();
        c.m();
        // 👉 calls W.m()

        A.R r = new W();
        r.m();
        // 👉 calls W.m()
    }
}