package threading;

class WorkerThreadLocalDemo extends Thread {
    // ThreadLocal variable (each thread gets its own copy)
    private static ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(() -> 0);

    private final String name;

    public WorkerThreadLocalDemo(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        System.out.println(name + " starting with value: " + threadLocal.get());

        for (int i = 1; i <= 3; i++) {
            threadLocal.set(threadLocal.get() + 1); // modify only this thread’s value
            System.out.println(name + " - iteration " + i + " - value: " + threadLocal.get());

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println(name + " final value: " + threadLocal.get());
    }
}