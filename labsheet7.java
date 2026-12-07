import java.util.Random;
import java.util.Scanner;
public class LabSheet7 {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== JAVA LAB SHEET 7: MULTITHREADING ===");
            System.out.println("Enter Question Number (1 to 15) to run, or 0 to Exit:");
            int choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            }

            System.out.println("\n--- Running Question " + choice + " ---");
            switch (choice) {
                case 1 -> question1();
                case 2 -> question2();
                case 3 -> question3();
                case 4 -> question4();
                case 5 -> question5();
                case 6 -> question6();
                case 7 -> question7();
                case 8 -> question8();
                case 9 -> question9();
                case 10 -> question10();
                case 11 -> question11();
                case 12 -> question12();
                case 13 -> question13();
                case 14 -> question14();
                case 15 -> question15();
                default -> System.out.println("Invalid choice! Enter 1-15.");
            }
        }
        sc.close();
    }

    // Q1: Extending Thread class
    static void question1() throws InterruptedException {
        class NameThread extends Thread {
            public void run() {
                for (int i = 1; i <= 5; i++) {
                    System.out.println("Alex (" + i + ")");
                    try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
                }
            }
        }
        NameThread t = new NameThread();
        t.start();
        t.join();
    }

    // Q2: Implementing Runnable interface
    static void question2() throws InterruptedException {
        Runnable task = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Alex (" + i + ")");
                try { Thread.sleep(200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }
        };
        Thread t = new Thread(task);
        t.start();
        t.join();
    }

    // Q3: Main thread name and priority
    static void question3() {
        Thread mainThread = Thread.currentThread();
        String originalName = mainThread.getName();
        System.out.println("Initial Name: " + originalName);
        System.out.println("Initial Priority: " + mainThread.getPriority());

        mainThread.setName("CustomMainThread");
        System.out.println("Updated Name: " + mainThread.getName());
        mainThread.setName(originalName); // Restoring original name
    }

    // Q4: Two threads counting 1 to 5
    static void question4() throws InterruptedException {
        Runnable counter = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println(Thread.currentThread().getName() + ": " + i);
            }
        };
        Thread t1 = new Thread(counter, "Thread-A");
        Thread t2 = new Thread(counter, "Thread-B");
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    // Q5: Reader, Writer, Logger with random sleep (0-500ms)
    static void question5() throws InterruptedException {
        Random rand = new Random();
        Runnable task = () -> {
            try {
                int delay = rand.nextInt(501);
                Thread.sleep(delay);
                System.out.println(Thread.currentThread().getName() + " (slept " + delay + "ms): Task completed");
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        };
        Thread r = new Thread(task, "Reader");
        Thread w = new Thread(task, "Writer");
        Thread l = new Thread(task, "Logger");
        r.start(); w.start(); l.start();
        r.join(); w.join(); l.join();
    }

    // Q6: isAlive() check
    static void question6() throws InterruptedException {
        Thread t = new Thread(() -> {
            try { Thread.sleep(300); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        System.out.println("Before start(): " + t.isAlive());
        t.start();
        System.out.println("While running: " + t.isAlive());
        t.join();
        System.out.println("After finish: " + t.isAlive());
    }

    // Q7: Long-running sum with join()
    static void question7() throws InterruptedException {
        Thread sumThread = new Thread(() -> {
            long sum = 0;
            for (int i = 1; i <= 10_000; i++) sum += i;
            System.out.println("Sum (1 to 10,000): " + sum);
        });
        sumThread.start();
        sumThread.join();
        System.out.println("Task finished");
    }

    // Q8: MAX_PRIORITY and MIN_PRIORITY
    static void question8() throws InterruptedException {
        Thread high = new Thread(() -> System.out.println("High priority running"), "HighThread");
        Thread low = new Thread(() -> System.out.println("Low priority running"), "LowThread");
        high.setPriority(Thread.MAX_PRIORITY);
        low.setPriority(Thread.MIN_PRIORITY);

        System.out.println(high.getName() + " Priority: " + high.getPriority());
        System.out.println(low.getName() + " Priority: " + low.getPriority());
        high.start(); low.start();
        high.join(); low.join();
    }

    // Q9: 5 threads with priorities 1 to 10
    static void question9() throws InterruptedException {
        int[] priorities = {1, 3, 5, 8, 10};
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> 
                System.out.println("Priority " + Thread.currentThread().getPriority() + " finished")
            );
            threads[i].setPriority(priorities[i]);
            threads[i].start();
        }
        for (Thread t : threads) t.join();
    }

    // Q10: Unsynchronized BankAccount (Race Condition)
    static void question10() throws InterruptedException {
        class Account {
            int balance = 2000;
            void withdraw(int amt) {
                if (balance >= amt) {
                    int temp = balance;
                    Thread.yield();
                    balance = temp - amt;
                }
            }
        }
        Account acc = new Account();
        Runnable task = () -> { for (int i = 0; i < 1000; i++) acc.withdraw(1); };
        Thread t1 = new Thread(task), t2 = new Thread(task);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Final Balance (Expected 0, Actual): " + acc.balance);
    }

    // Q11: Synchronized method BankAccount
    static void question11() throws InterruptedException {
        class SyncAccount {
            int balance = 2000;
            synchronized void withdraw(int amt) {
                if (balance >= amt) {
                    int temp = balance;
                    Thread.yield();
                    balance = temp - amt;
                }
            }
        }
        SyncAccount acc = new SyncAccount();
        Runnable task = () -> { for (int i = 0; i < 1000; i++) acc.withdraw(1); };
        Thread t1 = new Thread(task), t2 = new Thread(task);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Final Balance (Synchronized Method): " + acc.balance);
    }

    // Q12: Synchronized block with dedicated lock object
    static void question12() throws InterruptedException {
        class BlockAccount {
            int balance = 2000;
            final Object lock = new Object();
            void withdraw(int amt) {
                synchronized (lock) {
                    if (balance >= amt) {
                        int temp = balance;
                        Thread.yield();
                        balance = temp - amt;
                    }
                }
            }
        }
        BlockAccount acc = new BlockAccount();
        Runnable task = () -> { for (int i = 0; i < 1000; i++) acc.withdraw(1); };
        Thread t1 = new Thread(task), t2 = new Thread(task);
        t1.start(); t2.start(); t1.join(); t2.join();
        System.out.println("Final Balance (Synchronized Block): " + acc.balance);
    }

    // Q13: Producer-Consumer with wait() and notify()
    static void question13() throws InterruptedException {
        class Buffer {
            int data;
            boolean hasData = false;
            synchronized void produce(int val) throws InterruptedException {
                while (hasData) wait();
                data = val;
                hasData = true;
                System.out.println("Produced: " + val);
                notify();
            }
            synchronized void consume() throws InterruptedException {
                while (!hasData) wait();
                hasData = false;
                System.out.println("Consumed: " + data);
                notify();
            }
        }
        Buffer buf = new Buffer();
        Thread prod = new Thread(() -> {
            try { for (int i = 1; i <= 10; i++) buf.produce(i); } catch (InterruptedException ignored) {}
        });
        Thread cons = new Thread(() -> {
            try { for (int i = 1; i <= 10; i++) buf.consume(); } catch (InterruptedException ignored) {}
        });
        prod.start(); cons.start(); prod.join(); cons.join();
    }

    // Q14: Deadlock situation (Will hang the program!)
    static void question14() throws InterruptedException {
        System.out.println("WARNING: This will cause a permanent Deadlock! Stop manually.");
        Object Lock1 = new Object();
        Object Lock2 = new Object();
        Thread t1 = new Thread(() -> {
            synchronized (Lock1) {
                System.out.println("Thread 1: Holding Lock1...");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                System.out.println("Thread 1: Waiting for Lock2...");
                synchronized (Lock2) { System.out.println("Thread 1: Acquired both"); }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (Lock2) {
                System.out.println("Thread 2: Holding Lock2...");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                System.out.println("Thread 2: Waiting for Lock1...");
                synchronized (Lock1) { System.out.println("Thread 2: Acquired both"); }
            }
        });
        t1.start(); t2.start(); t1.join(); t2.join();
    }

    // Q15: Deadlock fixed by consistent lock ordering
    static void question15() throws InterruptedException {
        Object Lock1 = new Object();
        Object Lock2 = new Object();
        Thread t1 = new Thread(() -> {
            synchronized (Lock1) {
                System.out.println("Thread 1: Holding Lock1...");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (Lock2) { System.out.println("Thread 1: Acquired Lock1 & Lock2"); }
            }
        });
        Thread t2 = new Thread(() -> {
            synchronized (Lock1) {
                System.out.println("Thread 2: Holding Lock1...");
                try { Thread.sleep(100); } catch (InterruptedException ignored) {}
                synchronized (Lock2) { System.out.println("Thread 2: Acquired Lock1 & Lock2"); }
            }
        });
        t1.start(); t2.start(); t1.join(); t2.join();
    }
}