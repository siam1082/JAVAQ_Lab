interface A {
    void m(); // 👉 implicitly public abstract

    interface B { // 👉 by default public static
        void m2(); // 👉 public abstract
    }

    // private interface G {}
    // ❌ ERROR: interface inside interface cannot be private

    // static void m4();
    // ❌ ERROR: static method must have body (Java 8+)
}

// final interface X {}
// ❌ ERROR: interface cannot be final

// 🔹 Class implementing A
class R implements A {
    public void m() {
    }
    // ✔ must be public (interface method = public)
}

// class T implements B {}
// ❌ ERROR: B is inside A → must use A.B

class T implements A.B {
    public void m2() {
    }
}

// 🔹 Class with nested interfaces
class C {
    private interface Y {
    } // ✔ only usable inside C

    public interface Z {
    } // ✔ accessible everywhere
}

// class D implements C.Y {}
// ❌ ERROR: Y is private → not accessible

class Q implements C.Z {
} // ✔ allowed

public class Lab12_part2 {
    public static void main(String[] args) {

        A a = new R();
        a.m();
        // ✔ runtime: R.m()

        C.Z z = new Q();
        // ✔ interface reference holding object
    }
}