class A {
}

class B {
    public String toString() {
        return "This is B";
    }

    // protected void finalize() throws Throwable {
    // IO.println("B is going to Garbage");
    // }
    // ⚠ deprecated (modern Java-তে ব্যবহার করা হয় না)
}

class P {
}

class Q extends P {
}

public class Lab11_part3 {
    public static void main(String[] args) {

        A a = new A();
        B b = new B();

        IO.println(a);
        // 👉 internally calls a.toString()

        IO.println(a.toString());
        // 👉 default Object.toString()

        IO.println(b.toString());
        // 👉 overridden → "This is B"

        Object o = b;
        IO.println(o.toString());
        // 👉 runtime object = B → B.toString()

        IO.println(a.hashCode());
        IO.println(b.hashCode());
        // 👉 unique-ish integer (object identity)

        IO.println(a.equals(b));
        // 👉 false (different objects)

        A a2 = a;
        IO.println(a.equals(a2));
        // 👉 true (same reference)

        A a3 = new A();
        IO.println(a.equals(a3));
        // 👉 false (different objects)

        // A a4 = a.clone();
        // ❌ clone() protected → directly call করা যায় না

        P p = new P();
        Q q = new Q();

        IO.println(p instanceof P);
        // 👉 true

        // IO.println(p instanceof A);
        // ❌ unrelated classes → compile error

        IO.println(q instanceof P);
        // 👉 true (Q extends P)

        IO.println(q instanceof Object);
        // 👉 true (everything extends Object)
    }
}