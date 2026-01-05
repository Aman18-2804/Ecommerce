class JoinExample extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("child thread");

        }
    }
}
public class JoinDemo {

    public static void main(String[] args) throws InterruptedException {
         JoinExample j1 = new JoinExample();


        j1.start();
        j1.join(1000);//note:main jo line  execute karega wahi wait karega

        for(int i=1;i<=6;i++)
        {
            System.out.println("main-thread");
        }
    }
}
