package threading;

public class ThreadLocalDemo {
    public static void main(String[] args) {
        Thread t1 = new WorkerThreadLocalDemo("Thread-1");
        Thread t2 = new WorkerThreadLocalDemo("Thread-2");
        Thread t3 = new WorkerThreadLocalDemo("Thread-3");

        t1.start();
        t2.start();
        t3.start();
    }
}
