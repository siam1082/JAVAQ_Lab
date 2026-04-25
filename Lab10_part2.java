class A {
    int i = 10;

    {
        i++;
        // ✔ instance block → i = 10 → 11
    }
}

class B extends A {
    int j = 20;
    int i = 30; // ✔ hides A.i

    {
        i++;
        // ✔ B.i = 30 → 31

        super.i++;
        // ✔ A.i = 11 → 12
    }
}

class Lab10_part2 {
    public static void main(String[] args) {

        A a = new A();
        // ✔ a.i = 11

        B b = new B();
        /*
         * ✔ A part:
         * i = 10 → 11
         * ✔ B part:
         * i = 30 → 31
         * ✔ super.i:
         * 11 → 12
         */

        A a2 = new B();
        /*
         * ✔ same as above (B object)
         * ✔ but reference = A
         * ✔ so access only A.i = 12
         */

        // ------------------ ✔ CORRECT LINES ------------------

        // System.out.println(a.i+" "+b.i+" "+a2.i);
        // ✔ would print: 11 31 12

        // a.i++;
        // ✔ a.i = 11 → 12

        // System.out.println(a.i+" "+b.i);
        // ✔ would print: 12 31

        // a = b;
        // ✔ upcasting → a now refers to B object

        // a.i++;
        // ✔ modifies A.i of B object → 12 → 13

        // System.out.println(a.i+" "+b.i);
        // ✔ would print: 13 31

        // a2.i++;
        // ✔ modifies A.i of B object → 12 → 13

        // ------------------ ACTIVE LINE ------------------

        System.out.println(a.i + " " + b.i + " " + a2.i);
        /*
         * ✔ final output (no modifications applied):
         * 
         * a.i = 11
         * b.i = 31
         * a2.i = 12
         */

        // ------------------ ❌ WRONG LINE ------------------

        // System.out.println(a2.super.i);
        /*
         * ❌ ERROR:
         * super cannot be used outside class
         * only usable inside methods/constructors
         */
    }
}