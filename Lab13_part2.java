class A {
    public String toString() {
        return "ABC"; // 👉 print হলে "ABC" দেখাবে
    }
}

public class Lab13_part2 {

    static void m() {
        int i = 1 / 0;
        // ❌ ArithmeticException (divide by zero)
    }

    public static void main(String[] args) {

        System.out.println("Main Start");

        A a = new A();
        System.out.println(a);
        // 👉 calls toString() → "ABC"

        try {

            if (args.length == 0)
                m();
            // 👉 ArithmeticException হবে (if args empty)

            int c[] = { 1 };
            c[10] = 10;
            // ❌ ArrayIndexOutOfBoundsException

        }

        // catch(Exception e) ❌ wrong position
        // 👉 generic আগে দিলে নিচের specific unreachable

        catch (ArithmeticException e) {
            System.out.println(e);
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        }

        catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Main End");
    }
}