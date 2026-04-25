class A {
    public static void main(String[] args) {
        System.out.println("A.main()");
    }
}

public class Lab08_part2 {
    public static void main(String[] args) {
        System.out.println("Lab08_part2");
        main();
    }

    // ❌ ERROR: method main(String[]) is already defined in class Lab08_part2
    // public static void main(String[] args) {
    // System.out.println("Lab08_part2");
    // }

    public static void main() {
        System.out.println("main()");
    }
}