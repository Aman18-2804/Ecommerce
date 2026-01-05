class MyRunThread extends Thread{

}

public class RunOverride {
    public static void main(String[] args) {
        MyRunThread t = new MyRunThread();
        t.start();
        for(int i=1;i<=5;i++)
        {
            System.out.println("Main");
        }
    }
}
