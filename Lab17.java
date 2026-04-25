// -------- Functional Interfaces --------
interface F {
    int m();
    // 👉 no parameter, returns int
}

interface F2 {
    double m();
    // 👉 no parameter, returns double
}

interface G {
    boolean m(int n);
    // 👉 takes int, returns boolean
}

interface H {
    int m(int i, int j);
    // 👉 takes 2 int, returns int
}

// -------- Main class --------
public class Lab17 {

    public static void main(String[] args) {

        // -------- Lambda for H --------

        H h = (i, j) -> i + j;
        // 👉 lambda expression
        // 👉 (i, j) → parameters
        // 👉 i + j → return value

        IO.println(h.m(3, 4));
        // 👉 3 + 4 = 7

        // -------- Multi-line lambda --------

        H h2 = (i, j) -> {
            int sum = 0;

            for (int k = i; k <= j; k++) {
                sum += k;
                // 👉 i থেকে j পর্যন্ত যোগ
            }

            return sum;
            // 👉 block হলে return লিখতে হয়
        };

        IO.println(h2.m(1, 5));
        // 👉 1+2+3+4+5 = 15
    }
}