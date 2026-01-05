class MyThread extends Thread{
    @Override
    public void run() {
        for(int i=1;i<=5;i++)
        {
            System.out.println("Child Thread");
        }
    }
}

public class ThreadDemo {

    public static void main(String[] args) {
        MyThread t = new MyThread();
        t.start();
//        t.run()  here no multithreading
        for(int i=1;i<=5;i++)
        {
            System.out.println("main");
        }

    }

}
