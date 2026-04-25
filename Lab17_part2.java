// -------- Generic Functional Interface --------
interface I<T> {
    void m(T t);
    // 👉 takes parameter T, returns void
}

// -------- Custom Exception --------
class E extends Exception {
    E() {
        super("Exception:E");
    }
}

// -------- Functional Interface --------
interface F {
    int m();
    // 👉 no parameter, returns int
}

// -------- Class A --------
class A {

    static int x = 10; // 👉 static variable
    int y = 5; // 👉 instance variable

    static void m() {

        F f = () -> x * 2;
        // 👉 lambda captures static variable x

        IO.println(f.m());
        // 👉 10 * 2 = 20

        x = 20;

        IO.println(f.m());
        // 👉 20 * 2 = 40 (updated value)
    }

    void m2() {

        F f = () -> y * 2;
        // 👉 lambda captures instance variable y

        IO.println(f.m());
        // 👉 5 * 2 = 10

        y = 10;

        IO.println(f.m());
        // 👉 10 * 2 = 20 (updated value)
    }
}

// -------- Class B --------
class B {

    static void m() {

        int x = 10;
        // 👉 local variable

        F f = () -> x * 2;
        // 👉 lambda captures local variable

        IO.println(f.m());
        // 👉 10 * 2 = 20

        // x = 20; ❌
        // 👉 ERROR: local variable must be final/effectively final

        // IO.println(f.m());
    }
}

// -------- Main class --------
public class Lab17_part2 {

    public static void main(String[] args) {

        A.m();
        // 👉 static variable case

        A a = new A();
        a.m2();
        // 👉 instance variable case

        B.m();
        // 👉 local variable case
    }
}