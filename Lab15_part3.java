class Counter {

    int count = 0;
    // 👉 shared variable (সব thread এইটা use করবে)

    public synchronized void increment() {
        count++;
        // 🔥 synchronized method
        // 👉 এক সময় একটাই thread ঢুকতে পারবে
        // 👉 race condition prevent করে
    }
}

class CounterThread extends Thread {

    Counter counter;
    // 👉 reference to shared Counter object

    public CounterThread(Counter counter) {
        this.counter = counter;
        // 👉 shared object assign
    }

    public void run() {

        // 👉 এই method thread start হলে run হয়

        for (int i = 0; i < 1000; i++) {

            // synchronized(counter) {
            counter.increment();
            // }

            // 👉 1000 বার increment
            // 👉 synchronized না থাকলে problem হতো
        }
    }

    static CounterThread createAndRunCounterThread(Counter c) {

        CounterThread ct = new CounterThread(c);
        // 👉 নতুন thread object

        ct.start();
        // 👉 thread start (run() execute হবে)

        return ct;
        // 👉 reference return করা হচ্ছে
    }
}

public class Lab15_part3 {

    public static void main(String[] args) throws InterruptedException {

        Counter demo = new Counter();
        // 👉 shared Counter object (সব thread use করবে)

        // -------- Thread create --------

        CounterThread t1 = CounterThread.createAndRunCounterThread(demo);
        CounterThread t2 = CounterThread.createAndRunCounterThread(demo);
        // 👉 2টা thread same counter use করছে

        // -------- Wait for threads --------

        t1.join();
        t2.join();
        // 🔥 main thread wait করবে যতক্ষণ না t1 এবং t2 শেষ হয়

        // -------- Final Output --------

        IO.println("Final count: " + demo.count);
        // 👉 expected: 2000 (1000 + 1000)
    }
}