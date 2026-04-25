public class Lab14 {

    static void m() {

        if (true)
            return;
        // 🔥 immediately method exit

        try {
            int i = 1 / 0;
            System.out.println("NeverPrint");
        }

        catch (ArithmeticException e) {
            System.out.println(e);
            int j = 1 / 0;
        }

        finally {
            System.out.println("Finally:F1");
        }

        System.out.println("End.m()");
    }

    public static void main(String[] args) {

        System.out.println("main start");

        m();

        System.out.println("main end");
    }
}