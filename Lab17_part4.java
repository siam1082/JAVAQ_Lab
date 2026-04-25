import java.util.*;

// -------- Class C --------
class C {
    private int i; // 👉 value store

    C(int i) {
        this.i = i; // 👉 constructor দিয়ে value set
    }

    int getI() {
        return i; // 👉 value return করে
    }
}

// -------- Comparator class --------
class D {
    static int m(C c1, C c2) {
        return c2.getI() - c1.getI();
        // 🔥 IMPORTANT
        // 👉 compare function
        // 👉 normal হলে: c1 - c2
        // 👉 এখানে উল্টা: c2 - c1 (reverse)
    }
}

// -------- Main class --------
public class Lab17_part4 {

    public static void main(String[] args) {

        ArrayList<C> list = new ArrayList<>();

        list.add(new C(5));
        list.add(new C(3));
        list.add(new C(8));
        // 👉 list = [5, 3, 8]

        // -------- MIN বের করা --------
        C cmin = Collections.min(list, D::m);
        // 👉 D::m = comparator
        // 👉 internally:
        // (c1, c2) -> D.m(c1, c2)

        IO.println(cmin.getI());
        // 👉 expected: 3

        // -------- MAX বের করা --------
        C cmax = Collections.max(list, D::m);

        IO.println(cmax.getI());
        // 👉 expected: 8
    }
}