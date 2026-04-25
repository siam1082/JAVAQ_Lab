class E extends ClassNotFoundException {
    E() {
        super("Class Not Found!");
    }
}

public class ExceptionExam {
    public static void m() throws E {
        throw new E();
    }

    public static void m(int e) {
        try {
            System.out.println("e = " + e);
            return;
        } finally {
            System.out.println("Not Executed!");
        }
    }

    public static void main(String exc[]) {
        int e = exc.length;
        System.out.println("Total Arguments: " + e);
        if (e == 0)
            e = 100 / e;
        try {
            if (e == 1)
                e = e / (e - e);
            try {
                if (e == 2) {
                    int a[] = { 1 };
                    a[1] = 100;
                } else if (e == 3)
                    m();
                else
                    m(e);
            } catch (ArrayIndexOutOfBoundsException ex) {
                System.out.println("Class Found!");
            } finally {
                System.out.println("Un-reachable code");
            }
        } catch (ArithmeticException ex) {
            System.out.println("Array index not found");
        } catch (Exception ex) {
            System.out.println("Exception:" + ex);
        } finally {
            System.out.println("Finally Done");
        }
        System.out.println("Exception Ended");
    }
}