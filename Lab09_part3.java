public class Lab09_part3 {

    static void m(int... n) {
        System.out.println("m(int...)");
        System.out.println(n.length);
        for (int i : n) {
            System.out.println(i);
        }
    }

    static void m2(String... s) {
        System.out.println("m2()");
    }

    static void m(String s, int... n) {
        System.out.println("m(s,n)");
    }

    static void m(int n, int... m) {
        System.out.println("m(n,m)");
    }

    static void m(boolean... b) {
        System.out.println("m(b)");
    }

    // ❌ error: varargs must be last
    // static void m(String... s, int... n) {}

    // ❌ error: varargs must be last
    // static void m(String... s, int n) {}

    public static void main(String[] args) {

        // 🔹 Working calls

        // m(10); // ❌ ambiguous (int... vs int,int...)
        // m(1,2,3); // ❌ ambiguous
        // m(1,2); // ❌ ambiguous

         m2("A"); // ✔ m2()

        m("A"); // ✔ m(String, int...) → m(s,n)

        // m(1); // ❌ ambiguous
        // m(); // ❌ ambiguous (int... vs boolean...)

        m(true); // ✔ m(boolean...) → m(b)

        // m(1,2,3); // ❌ ambiguous again
    }
}