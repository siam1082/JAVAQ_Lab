public class Lab13_part3 {

    static void m() {

        try {

            try {
                int j = 1 / 0;
                // ❌ ArithmeticException
            }

            // catch(ArithmeticException e) {IO.println("NestedTry");}
            // ❌ যদি এটা থাকত → এখানেই handle হয়ে যেত

            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("NestedTry");
            }
            // ❌ ArithmeticException match করে না → skip

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("OuterTry");
        }

        catch (ArithmeticException e) {
            System.out.println("OuterTry");

            int k = 1 / 0;
            // ❌ আবার নতুন ArithmeticException throw হচ্ছে
        }
    }

    public static void main(String[] args) {

        System.out.println("MainStart");

        try {
            m();
        } catch (ArithmeticException e) {

            System.out.println("MainCatch()");

            int i = 1 / 0;
            // ❌ আবার exception → NO further catch → program crash
        }

        System.out.println("MainEnd"); // ❌ execute হবে না
    }
}