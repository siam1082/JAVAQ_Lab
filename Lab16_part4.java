// -------- Generic class with bounded type --------
class A<T extends Number> {
    // 👉 T must be subclass of Number (Integer, Double, etc.)

    double m(T[] ar) {
        double sum = 0;

        for (T t : ar) {
            sum += t.doubleValue();
            // 👉 Number class এর method ব্যবহার করা যাচ্ছে
        }

        return sum;
    }
}

// -------- Simple inheritance hierarchy --------
class C {
    int i = 10;
    // 👉 base value
}

class D extends C {
    D() {
        i = 20;
        // 👉 override value
    }
}

class E extends D {
    E() {
        i = 30;
        // 👉 override again
    }
}

// -------- Generic class with bound (C hierarchy) --------
class B<T extends C> {
    // 👉 T must be C বা তার subclass (D, E)

    int m(T[] t) {
        int sum = 0;

        for (T t1 : t) {
            sum += t1.i;
            // 👉 safe access (because T extends C)
        }

        return sum;
    }
}

// -------- Main class --------
public class Lab16_part4 {

    public static void main(String[] args) {

        // -------- Part 1: Number generic --------

        A<Integer> a1 = new A<Integer>();
        Integer[] ar1 = { 1, 2, 3, 4, 5 };

        IO.println("Sum of ar1: " + a1.m(ar1));
        // 👉 1+2+3+4+5 = 15.0

        A<Double> a2 = new A<Double>();
        Double[] ar2 = { 1.5, 2.5, 3.5 };

        IO.println("Sum of ar2: " + a2.m(ar2));
        // 👉 1.5+2.5+3.5 = 7.5

        // A<String> a3 = new A<String>();
        // ❌ ERROR: String is not a subclass of Number

        // -------- Part 2: C hierarchy generic --------

        B<C> b1 = new B<C>();

        C[] ar3 = { new C(), new C(), new C() };
        // 👉 each C has i = 10

        IO.println(b1.m(ar3));
        // 👉 10 + 10 + 10 = 30

        B<D> b2 = new B<D>();

        D[] ar4 = { new D(), new D(), new D() };
        // 👉 each D has i = 20

        IO.println(b2.m(ar4));
        // 👉 20 + 20 + 20 = 60

        B<E> b3 = new B<E>();

        E[] ar5 = { new E(), new E(), new E() };
        // 👉 each E has i = 30

        IO.println(b3.m(ar5));
        // 👉 30 + 30 + 30 = 90
    }
}