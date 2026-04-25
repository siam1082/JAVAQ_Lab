// -------- Class A --------
class A {
    static int m(int n) {
        return n * n; // 👉 static method
    }

    int m2(int n) {
        return n * n * 2; // 👉 instance method
    }

    A() {
    } // 👉 constructor
}

// -------- Generic class --------
class B {
    static <T> T m(T t) {
        return t; // 👉 generic method (same value return)
    }
}

// -------- Functional Interfaces --------
interface F {
    int m(int n);
}
// 👉 takes int → returns int

interface G {
    int m(A a, int n);
}
// 👉 takes (A, int) → returns int

interface H {
    A m();
}
// 👉 returns A object

interface I<T> {
    T m(T t);
}
// 👉 generic interface

// -------- Main --------
public class Lab17_part3 {

    public static void main(String[] args) {

        // -------- 1. Static method reference --------
        F f = A::m;
        // 👉 A.m(int) → n*n

        IO.println(f.m(5));
        // 👉 5*5 = 25

        // -------- 2. Instance method reference (object) --------
        A a = new A();

        f = a::m2;
        // 👉 a.m2(int)

        IO.println(f.m(5));
        // 👉 5*5*2 = 50

        // f = A::m2; ❌
        // 👉 invalid (no object reference)

        // -------- 3. Instance method reference (class style) --------
        G g = A::m2;
        // 👉 internally:
        // (A obj, int n) -> obj.m2(n)

        IO.println(g.m(new A(), 5));
        // 👉 5*5*2 = 50

        // -------- 4. Constructor reference --------
        H h = A::new;
        // 👉 calls A()

        IO.println(h.m());
        // 👉 prints object reference (A@xxxx)

        // -------- 5. Generic method reference --------
        I<Integer> i = B::m;
        // 👉 B.m(T t)

        IO.println(i.m(5));
        // 👉 returns 5
    }
}