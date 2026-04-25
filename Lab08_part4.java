class A {
    int i = 10;

    A() {
        System.out.println("A()");
    }

    A(int i) {

        // ❌ error: constructor call must be FIRST statement
        // this.i = i;

        // ❌ error: cannot call constructor like a normal method
        // A();

        System.out.println("BeforeThis");

        this(); // ✔ calls A()

        this.i = i;

        System.out.println("A(i)");
    }

    A(String s) {
        System.out.println("A(s)");
    }

    // void A() {System.out.println("mA()");} // ❌ not constructor, just a method

    void m() {
        // ❌ error: constructor call only allowed inside constructor
        // this();
    }
}

public class Lab08_part4 {
    public static void main(String[] args) {

        new A();
        new A(0);
        new A("ABC");
    }
}