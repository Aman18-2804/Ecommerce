class MyThread3 extends Thread
{
    @Override
    public void run() {
        for (int i = 1; i < 5; i++) {
            System.out.println(getName() + " : " + i);
            Thread.yield();
            //yield method says that i am willing to stop for cpu utilization then you can give
            //the equal chance to the other thread for execution
        }
    }
}

public class YieldDemo {
    public static void main(String[] args) {
        //create two thread
        MyThread3 t1 = new MyThread3();
        MyThread3 t2 = new MyThread3();

        t1.start();
        t2.start();//created the thread
    }
}
