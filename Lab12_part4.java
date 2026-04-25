interface A {

    // default void m();
    // ❌ ERROR: default method must have body

    default void m() {
    }
    // ✔ default method (has body)
}

interface B {
    default void m() {
    }
    // ✔ same method name + same signature
}

// class W implements A {}
// ✔ allowed (only one default method → no conflict)

// class W implements A, B {}
// ❌ ERROR:
// both A and B have default m()
// → conflict (diamond problem)

class W implements A, B {

    public void m() {
    }
    // ✔ MUST override to resolve conflict
}

public class Lab12_part4 {
    public static void main(String[] args) {
        W w = new W();
        w.m(); // calls overridden method
    }
}