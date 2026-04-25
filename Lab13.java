interface A {
    void m();
    // 👉 public abstract by default
}

interface B {

    // static void m();
    // ❌ ERROR: static method must have body

    static void m() {
        System.out.println("B.m()");

        psm();
        // ✔ calling private static method

        // pm();
        // ❌ ERROR: non-static method cannot be called from static
    }

    // private void pm();
    // ❌ ERROR: private method must have body

    default void dm() {
        pm();
        // ✔ default method can call private method
    }

    private void pm() {
        System.out.println("B.pm()");
    }
    // ✔ only usable inside interface

    private static void psm() {
        System.out.println("B.psm()");
    }
    // ✔ static private helper
}

interface D {
    void md();
}

interface C extends B, D {
}
// ✔ multiple interface inheritance

class X implements B {

    void m2() {

        // pm();
        // ❌ ERROR: pm() is private → not visible here

    }
}

class Y implements C {

    public void md() {
        System.out.println("Y.md()");
    }
    // ✔ must implement md() from D

    // dm() inherited from B (default)
}

public class Lab13 {

    public static void main(String[] args) {

        A a;

        // a = new A();
        // ❌ ERROR: interface cannot be instantiated

        a = new A() {
            public void m() {
                System.out.println("Anno.m()");
            }
        };
        // ✔ anonymous class implementing A

        a.m();
        // 👉 Output: Anno.m()

        B.m();
        // ✔ static method call (must use interface name)

        // C.m();
        // ❌ ERROR: static method not inherited

        // X.m();
        // ❌ ERROR: static method belongs to B only

        // B.pm();
        // ❌ ERROR: private method not accessible

        B b = new Y();
        // 👉 reference = B, object = Y

        // b.md();
        // ❌ ERROR: B type → md() not visible

        D d = (D) b;
        // ✔ casting (safe, object is Y)

        d.md();
        // 👉 Output: Y.md()
    }
}