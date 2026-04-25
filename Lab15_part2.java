class A implements Runnable {
    public void run() {

        IO.println("ChildThrd");
        // 👉 Runnable দিয়ে create করা thread এর run()

        Thread t = Thread.currentThread();
        // 👉 বর্তমানে যে thread run করছে সেটা নেওয়া

        IO.println(t);
        // 👉 thread info (name, priority, group)

        IO.println(t.threadId());
        // 👉 thread id

        IO.println(t.getName());
        // 👉 thread name (default: Thread-0)

        IO.println(t.getPriority());
        // 👉 thread priority (default: 5)

        IO.println("ChildThrd Ended");
    }
}

class B extends Thread {
    public void run() {

        IO.println("ChildThrdExt");
        // 👉 Thread class extend করে thread

        Thread t = Thread.currentThread();

        IO.println(t);
        IO.println(t.threadId());
        IO.println(t.getName());
        IO.println(t.getPriority());

        IO.println("ChildThrdExt Ended");
    }
}

public class Lab15_part2 {

    public static void main(String[] args) throws InterruptedException {

        Thread t = Thread.currentThread();
        // 👉 main thread

        IO.println(t);
        IO.println(t.threadId());
        IO.println(t.getName());
        IO.println(t.getPriority());
        // 👉 main thread info print

        // -------- Thread create করার 3টা way --------

        // Thread ct = new Thread(new A());
        // ct.start();
        // 👉 Runnable implementation use করে

        // B ct = new B();
        // ct.start();
        // 👉 Thread class extend করে

        // -------- Anonymous Thread --------
        Thread ct = new Thread() {

            public void run() {

                IO.println("ChildThrdAnno");
                // 👉 anonymous thread start

                Thread t = Thread.currentThread();

                IO.println(t);
                IO.println(t.threadId());
                IO.println(t.getName());
                IO.println(t.getPriority());

                IO.println("ChildThrdAnno Ended");
            }
        };

        ct.start();
        // 👉 নতুন thread শুরু

        ct.join();
        // 🔥 IMPORTANT
        // 👉 main thread wait করবে যতক্ষণ না child thread শেষ হয়

        IO.println("MainThrd Ended");
        // 👉 child শেষ হওয়ার পরই print হবে

        // -------- Optional operations --------

        // Thread.sleep(1000);
        // 👉 1 sec pause

        // t.setName("A");
        // 👉 main thread এর নাম change

        // t.setPriority(10);
        // 👉 priority change

        // IO.println(t.getName());
        // IO.println(t.getPriority());
    }
}