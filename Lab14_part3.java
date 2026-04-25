public class Lab14_part3 {

    public static void main(String[] args) throws Exception {

        try {

            NullPointerException n = new NullPointerException();
            // 👉 lowest level cause

            ArithmeticException a = new ArithmeticException();
            // 👉 middle level

            a.initCause(n);
            // 👉 a → caused by n

            // a.initCause(n);
            // ❌ ERROR: cause already set (cannot overwrite)

            Exception e = new Exception("MSG", a);
            // 👉 top level exception
            // 👉 e → caused by a → caused by n

            throw e;

        } catch (Exception e) {

            IO.println(e);
            // 👉 prints top exception

            var c = e.getCause();

            while (c != null) {
                IO.println(c);
                c = c.getCause();
                // 👉 traverse chain
            }
        }
    }
}