// final abstract class Q {} 
// ❌ ERROR:
// abstract → must be extended
// final → cannot be extended
// 👉 conflict

final class A {
}
// class B extends A {}
// ❌ ERROR: cannot inherit from final class

class C {
    final void m() {
    }
}
// class D extends C { void m() {} }
// ❌ ERROR: final method cannot be overridden

// class E { final void m(); }
// ❌ ERROR: method must have body (not abstract)

// 🔹 Inheritance chain
class P {
    int i = 10; // default value
}

class Q extends P {
    int j = 20;

    Q() {
        i = 40; // modifies inherited i
    }
}

class R extends Q {
    int k = 30;

    R() {
        i = 50; // modifies i again
        j = 60; // modifies j
    }
}

// class X extends P,Q {}
// ❌ ERROR: Java does not support multiple inheritance (class)

public class Lab11_part2 {

    // 🔹 Method returning parent type
    static P m(int n) {
        switch (n) {
            case 0:
                return new P(); // ✔ P object

            case 1:
                return new Q(); // ✔ Q object (upcasting)

            default:
                return new R(); // ✔ R object (upcasting)
        }
    }

    public static void main(String[] args) {

        // 🔹 Case 1
        var a = m(0);
        // 👉 returns new P()
        // 👉 a type = P

        IO.println(a.i);
        // 👉 prints 10

        // 🔹 Case 2
        var b = m(1);
        // 👉 returns new Q()
        // 👉 Q constructor → i = 40

        IO.println(b.i);
        // 👉 prints 40

        // Q q = m(1);
        // ❌ ERROR:
        // m() returns P type
        // cannot assign to Q directly

        // ✔ Correct:
        // Q q = (Q) m(1);

        // 🔹 Object type vs reference type
        Object o = m(1);
        // 👉 Object reference holds Q object

        // IO.println(o.i);
        // ❌ ERROR:
        // Object class has no variable i

        // 🔹 Case 3
        var c = m(2);
        // 👉 returns new R()

        IO.println(c.i);
        // 👉 R constructor → i = 50

        // 🔹 Runtime class detection
        IO.println(a.getClass().getName());
        // 👉 prints: P

        IO.println(b.getClass().getName());
        // 👉 prints: Q

        IO.println(c.getClass().getName());
        // 👉 prints: R
    }
}