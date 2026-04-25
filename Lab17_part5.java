import java.util.function.*;

public class Lab17_part5 {

    public static void main(String[] args) {

        // -------- 1. UnaryOperator --------
        UnaryOperator<Integer> u = x -> x * x;
        // 👉 input: Integer
        // 👉 output: Integer (same type)
        // 👉 কাজ: number square করা

        IO.println(u.apply(5));
        // 👉 5*5 = 25

        // -------- 2. BinaryOperator --------
        BinaryOperator<Integer> b = (x, y) -> x + y;
        // 👉 input: 2টা Integer
        // 👉 output: Integer
        // 👉 কাজ: যোগ করা

        IO.println(b.apply(3, 4));
        // 👉 3+4 = 7

        // -------- 3. Consumer --------
        Consumer<String> c = s -> IO.println("Hello, " + s + "!");
        // 👉 input নেয়
        // 👉 কিছু print করে
        // 👉 return কিছু করে না

        c.accept("Bob");
        // 👉 Hello, Bob!

        // -------- 4. Supplier --------
        Supplier<Double> s = () -> Math.random();
        // 👉 কোনো input নাই
        // 👉 output দেয় (random number)

        IO.println(s.get());
        // 👉 random number (0.0 - 1.0)

        // -------- 5. Function --------
        Function<Integer, Integer> f = x -> x * 2;
        // 👉 input: Integer
        // 👉 output: Integer
        // 👉 কাজ: double করা

        IO.println(f.apply(10));
        // 👉 20

        // -------- 6. Predicate --------
        Predicate<String> p = z -> z.length() > 5;
        // 👉 input: String
        // 👉 output: boolean
        // 👉 condition check

        IO.println(p.test("Hello"));
        // 👉 false (length = 5)
    }
}