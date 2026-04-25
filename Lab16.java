import java.lang.reflect.*;

class A {
}

class B extends A {

    int i; // 👉 instance field (default access)
    static int j; // 👉 static field

    public void m(int k) {
    }
    // 👉 public method

    private static void m() {
    }
    // 👉 private static method (overloaded)
}

public class Lab16 {

    public static void main(String[] args) {

        Class<?> b = B.class;
        // 👉 B class এর metadata (reflection object)

        IO.println(b.getName());
        // 👉 full class name

        IO.println("Modifiers: " + Modifier.toString(b.getModifiers()));
        // 👉 class modifier (public/private etc.)

        IO.println("Is Interface:" + b.isInterface());
        IO.println("Is Enum:" + b.isEnum());
        IO.println("Is Annotation:" + b.isAnnotation());
        // 👉 class type check

        IO.println("Superclass:" + b.getSuperclass());
        // 👉 parent class

        IO.println("Methods:");
        for (Method m : b.getDeclaredMethods()) {
            IO.println(m.getName() + ", " + Modifier.toString(m.getModifiers()));
            // 👉 method name + modifier
        }

        IO.println("Fields:");
        for (Field f : b.getDeclaredFields()) {
            IO.println(f.getName() + ", " + Modifier.toString(f.getModifiers()));
            // 👉 field name + modifier
        }
    }
}