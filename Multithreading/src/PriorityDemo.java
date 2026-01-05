class MyThread2 extends Thread
{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getPriority());

    }
}

public class PriorityDemo {
    public static void main(String[] args) {
        MyThread2 t1 = new MyThread2();
        t1.setName("Thread-1");
        t1.setPriority(Thread.NORM_PRIORITY); //default priorities

        MyThread2 t2 = new MyThread2();
        t2.setName("Thread-2");
        t2.setPriority(Thread.MAX_PRIORITY); //max priority = 10;

        MyThread2 t3 = new MyThread2();
        t3.setName("Thread-3");
        t3.setPriority(Thread.MIN_PRIORITY);//min priority = 1;

        t1.start();
        t2.start();
        t3.start();
    }
}
