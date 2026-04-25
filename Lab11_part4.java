abstract class A {
    abstract void m(); // 👉 abstract method (must override)
}

class B {
    B() {

        // 🔹 Anonymous class #1
        A a = new A() {
            void m() {
                System.out.println("AnnoA.m()");
            }
        };
        // 👉 new A() { ... } → creates unnamed subclass of A
        // 👉 overrides m()

        a.m();
        // 👉 calls overridden method → AnnoA.m()

        // 🔹 Anonymous class #2
        A a2 = new A() {
            void m() {
                System.out.println("AnnoA.m_DIFF()");
            }

            void m2() {
                System.out.println("AnnoA.m2()");
            }
        };
        // 👉 new subclass of A with extra method m2()

        a2.m();
        // 👉 calls overridden m()

        // a2.m2();
        // ❌ ERROR:
        // reference type = A
        // A class e m2() nai
    }
}

public class Lab11_part4 {
    public static void main(String[] args) {
        new B();
        // 👉 triggers constructor of B
    }
}