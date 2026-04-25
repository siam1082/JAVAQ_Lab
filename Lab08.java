public class Lab08 {

    // 🔹 Initializer Block 1 (forward assignment allowed)
    {
        i = 20; // Forward reference (assignment OK)
        //System.out.println("BL00|" + i); // ❌ illegal forward reference if before
        // declaration
    // j = 10; // ❌ cannot find symbol
    }

    int i;

    // 🔹 Initializer Block 2
    {
        System.out.println("BL01|" + i);
    }

    String s = "AB";

    // 🔹 Initializer Block 3
    {
        System.out.println("BL02");
        s += "123";

        A: { // labeled block
            System.out.println("BL02:SBL01");
        }

        m();
    }

    // 🔹 Constructor
    Lab08() {
        System.out.println("Const.");
    }

    void m() {
        System.out.println("m()");
    }

    public static void main(String[] args) {

        System.out.println("Main Starts");

        // Lab08 a; // only declaration (no execution)
        // new Lab08(); // anonymous object
        // new Lab08();

        Lab08 a = new Lab08();

        System.out.println(a.i);
    }

    // 🔹 Initializer Block 4 (appears last, executes before constructor)
    {
        System.out.println("BL03");
        i++;
    }
}