class A {
    int i = 10;
}

class B extends A {
    int j = 20;
}

class C {
}

public class Lab10 {
    public static void main(String[] args) {

        System.out.println("Main Starts");

        A a = new A(); // A object → i=10
        B b = new B(); // B object → i=10 (inherited), j=20

        // a = new C();
        // ❌ ERROR: C is unrelated to A

        A a2 = new B();
        // ✔ Upcasting
        // a2 type = A, object = B

        // B b2 = new A();
        // ❌ ERROR: cannot assign parent to child

        System.out.println(a.i + " " + b.i + " " + a2.i);
        /*
         * a.i = 10
         * b.i = 10 (inherited)
         * a2.i = 10 (B object but A reference)
         */

        System.out.println(b.j);
        // ✔ j exists in B → prints 20

        // System.out.println(a2.j);
        // ❌ ERROR: reference type A → cannot see j

        // B b2 = a2;
        // ❌ ERROR: needs explicit cast

        B b2 = (B) a2;
        // ✔ Downcasting (SAFE)
        // because object is actually B

        System.out.println(b2.j);
        // ✔ prints 20

        // B b3 = (B) a;
        // ❌ RUNTIME ERROR (ClassCastException)
        // because object is A, not B

        C c = new C();

        // B b4 = (B) c;
        // ❌ ERROR: unrelated classes
    }
}