class Addition
{
    int sum=0;

    synchronized public void add()
    {
        sum = sum + 1;
    }
}

class MyThread4 extends Thread{

    Addition add;
    MyThread4(Addition add)
    {
       this.add = add;
    }
    @Override
    public void run() {

     for(int i=1;i<=1000;i++)
     {
         add.add();
     }
    }
}

class MyThread5 extends Thread{

    Addition add;
    MyThread5(Addition add)
    {
        this.add = add;
    }
    @Override
    public void run() {

        for(int i=1;i<=1000;i++)
        {
            add.add();
        }
    }
}
public class Problem {
    public static void main(String[] args) throws InterruptedException {
          Addition addition = new Addition();
          MyThread4 t4 = new MyThread4(addition);
          MyThread5 t5 = new MyThread5(addition);

          t4.start();
          t5.start();

          t4.join();
          t5.join();

        System.out.println("Final sum :"+addition.sum);
    }
}
