class A {

    void m() {
        System.out.println("m()");
    }

    // ❌ Duplicate signature not allowed
    // void m(int i) {System.out.println("m(i)");}
    // int m(int i) {return 10;} // ❌ same parameter → only return type different →
    // error

    // Uncomment করলে ambiguity / different behavior change হবে
    // void m(byte b) {System.out.println("m(b)");}

    // void m(long i) {System.out.println("m(l)");}

    void m(double d) {
        System.out.println("m(d)");
    }

    // void m(float f) {System.out.println("m(f)");}

    void m(String s) {
        System.out.println("m(s)");
    }

    void m(int i, long l) {
        System.out.println("m(i,l)");
    }

    void m(int i, byte b) {
        System.out.println("m(i,b)");
    }
}

public class Lab08_part3 {

    public static void main(String[] args) {

        A a = new A();

        a.m();
        // ✔ exact match → m()

        a.m(256);
        // 256 = int
        // ❌ no m(int)
        // ✔ int → double (widening)
        // 👉 calls m(double)

        // a.m(10);
        // ✔ actually NO error in this code
        // same logic → int → double → m(double)

        a.m((byte) 10);
        // ✔ manual casting
        // int → byte (narrowing) → MUST cast
        // then byte → double → calls m(double)

        a.m(10l);
        // long → double (widening)
        // 👉 m(double)

        a.m(10, 10l);
        // exact match → m(int, long)

        a.m(10, 10);
        // (int, int)
        // options:
        // m(int, long) → int → long ✔
        // m(int, byte) → int → byte ❌ narrowing
        // 👉 chooses m(int, long)

        a.m(10, (byte) 10);
        // exact match → m(int, byte)
    }
}