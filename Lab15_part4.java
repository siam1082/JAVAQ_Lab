enum A {

    B(4), C(2), D(5), E(9);
    // 👉 enum constants (object এর মতো কাজ করে)

    int i;
    // 👉 instance variable

    A(int j) {
        IO.println("enumA");
        // 🔥 constructor call হবে প্রতিটা constant এর জন্য

        i = j;
        // 👉 value assign
    }

    int m(int j) {
        return i * j;
        // 👉 method using instance variable
    }
}

public class Lab15_part4 {

    public static void main(String[] args) {

        A a = A.B;
        // 👉 enum object reference

        IO.println(a);
        // 👉 prints: B

        for (A a2 : A.values()) {

            IO.println(
                    a2 + ":" +
                            a2.ordinal() + ":" +
                            a2.i + ":" +
                            a2.m(5));
        }
    }
}
