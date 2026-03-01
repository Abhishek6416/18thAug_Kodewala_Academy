package com.kodewala.threads.bank.app;

// 1. The Resource Class
class PrintNumber {
    
    // SCENARIO 1 & 2: To test "Unsynchronized", remove the 'synchronized' keyword below.
    // SCENARIO 2: Keep 'synchronized' to see ordered output.
    public synchronized void display() {
        // Loop from 1 to 5 as requested
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " -> Number: " + i);
            
            // Adding a small delay to make the thread switching/interleaving more obvious
            try {
                Thread.sleep(500); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("-------------------------");
    }
}

// 2. The Thread Class
class PrintThread extends Thread {
    
    PrintNumber printNumberRef;

    // CONSTRUCTOR: This fixes the NullPointerException from your original code.
    // We must pass the object instance to the thread so it knows WHICH object to lock/print.
    public PrintThread(PrintNumber ptr, String name) {
        this.printNumberRef = ptr;
        this.setName(name);
    }

    @Override
    public void run() {
        printNumberRef.display();
    }
}

// 3. Main Class
public class ThreadLockConcept {

    public static void main(String[] args) {
        
        System.out.println("=== Starting Thread Demonstration ===");

        // =================================================================
        // SCENARIO 2 (Recommended): SAME Object, Synchronized Method
        // =================================================================
        // We create ONE single instance of the resource.
        PrintNumber sharedObject = new PrintNumber();

        // We pass the SAME 'sharedObject' to all threads.
        // If the method is synchronized, T2 cannot enter while T1 is working.
        PrintThread t1 = new PrintThread(sharedObject, "Thread-1");
        PrintThread t2 = new PrintThread(sharedObject, "Thread-2");
        PrintThread t3 = new PrintThread(sharedObject, "Thread-3");
        PrintThread t4 = new PrintThread(sharedObject, "Thread-4");
        PrintThread t5 = new PrintThread(sharedObject, "Thread-5");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        // =================================================================
        // SCENARIO 3: DIFFERENT Objects (Uncomment below to test)
        // =================================================================
        /*
        // If we create DIFFERENT objects for every thread, synchronization 
        // will NOT work because locks are based on the specific object instance (this).
        // T1 locks obj1, T2 locks obj2... they don't block each other.
        
        PrintThread t1 = new PrintThread(new PrintNumber(), "Thread-1");
        PrintThread t2 = new PrintThread(new PrintNumber(), "Thread-2");
        PrintThread t3 = new PrintThread(new PrintNumber(), "Thread-3");
        PrintThread t4 = new PrintThread(new PrintNumber(), "Thread-4");
        PrintThread t5 = new PrintThread(new PrintNumber(), "Thread-5");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        */
    }
}