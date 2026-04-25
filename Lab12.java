interface A {

    // {}
    // ❌ ERROR: initializer block not allowed in interface

    // static {}
    // ❌ ERROR: static block also not allowed in interface

    // int i;
    // ❌ ERROR: must initialize (interface variables are constants)

    int i = 10;
    // ✔ automatically: public static final int i = 10

    public static final int j = 20;
    // ✔ same thing written explicitly

    void m();
    // ✔ public abstract by default

    // void m2() {}
    // ❌ ERROR: abstract methods cannot have body

    abstract void m2();
    // ✔ valid

    // public void m3();
    // ✔ also valid (same as above)

    // final void m5();
    // ❌ ERROR: interface methods cannot be final

    // final void m5() {}
    // ❌ ERROR: cannot be final + cannot have body
}

// class H implements A {}
// ❌ ERROR: must implement m() and m2()

abstract class H implements A {
}
// ✔ allowed (abstract class → no need to implement methods)

class K implements A {

    public void m() {
    }
    // ✔ must be public (interface method is public)

    public void m2() {
    }
    // ✔ must be public

    void m4() {
    }
    // ✔ extra method (not part of interface)
}

public class Lab12 {
    public static void main(String[] args) {

        A a;

        // A a2 = new A();
        // ❌ ERROR: interface cannot be instantiated

        a = new K();
        // ✔ reference = A, object = K

        a.m();
        a.m2();

        // a.m4();
        // ❌ ERROR: A type → m4() not visible

        System.out.println(A.i + " " + A.j);
        // ✔ static access (recommended)

        K k = new K();
        System.out.println(k.i + " " + k.j);
        // ✔ works, but actually accessing static variables
    }
}