// -------- Base classes & interfaces --------
class A {
}
// 👉 base class

interface X {
}
// 👉 interface X

interface Y {
}
// 👉 interface Y

// -------- Different combinations --------
class B extends A {
}
// 👉 only extends A (X নাই)

class C implements X {
}
// 👉 only implements X (A নাই)

class D extends A implements X {
}
// 👉 BOTH A + X ✔ (GA এর জন্য valid)

class E implements X, Y {
}
// 👉 BOTH X + Y ✔ (GB এর জন্য valid)

// -------- Multiple bound generics --------
class GA<T extends A & X> {
}
// 👉 T must:
// 1. extend class A
// 2. implement interface X

// class GA<T extends X & A> {} ❌
// 👉 ERROR: class must come first

// class GD<T extends A & B> {} ❌
// 👉 ERROR: multiple class not allowed

class GB<T extends X & Y> {
}
// 👉 T must implement BOTH X and Y

// -------- Generic method class --------
class M {

    public <T> void m() {
    }
    // 👉 generic method (no parameter)

    public <T> void m(T t) {
    }
    // 👉 generic method with 1 parameter

    public <T> T m2(T t) {
        return t;
        // 👉 return same type
    }

    // public <V> void m(V t) {} ❌
    // 👉 ERROR: same signature as m(T t)

    public <T> void m(T[] t) {
    }
    // 👉 array parameter

    public <T, V> void m(T t, V v) {
    }
    // 👉 two parameters

    // <T> M(T t) {} ❌
    // 👉 constructor এ generic এভাবে declare করা যায় না
}

// -------- Main class --------
public class Lab16_part5 {

    public static void main(String[] args) {

        // -------- GA পরীক্ষা --------

        // GA<B> ga = new GA<B>(); ❌
        // 👉 B extends A but NOT X

        // GA<C> ga = new GA<C>(); ❌
        // 👉 C implements X but NOT A

        GA<D> ga = new GA<D>();
        // 👉 D extends A AND implements X ✔

        // -------- GB পরীক্ষা --------

        // GB<C> gb = new GB<C>(); ❌
        // 👉 C implements X but NOT Y

        GB<E> gb = new GB<E>();
        // 👉 E implements X AND Y ✔

        // -------- Generic methods --------

        M a = new M();

        a.m();
        // 👉 calls m() (no argument)

        a.<Integer>m();
        // 👉 explicitly generic type define

        a.m(10);
        // 👉 calls m(T t) → T = Integer

        a.m(10, "Hello");
        // 👉 calls m(T t, V v)
        // 👉 T = Integer, V = String

        a.m(10, 2.3);
        // 👉 calls m(T t, V v)
        // 👉 T = Integer, V = Double
    }
}