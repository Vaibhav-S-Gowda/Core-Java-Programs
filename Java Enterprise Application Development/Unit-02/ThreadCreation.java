class ThreadEx extends Thread {
    @Override
    public void run() {
        System.out.println("Hello " + this.getName());
    }
}

public class ThreadCreation {
    public static void main(String...args) {
        ThreadEx t1 = new ThreadEx();
        t1.start();
        ThreadEx t2 = new ThreadEx();
        t2.start();
        ThreadEx t3 = new ThreadEx();
        t3.start();
        t1.setName("Thread 1");
        t1.setPriority(Thread.NORM_PRIORITY);
        t2.setName("Thread 2");
        t2.setPriority(Thread.MIN_PRIORITY);
        t3.setName("Thread 3");
        t3.setPriority(Thread.MAX_PRIORITY);
    }
}
