package AdvanceMultithreading;

public class ThreadB extends  Thread{
    @Override
    public void run() {
        for(int i = 0;i<5;i++)
        {
            System.out.println("Hello....");
        }
    }
}

class Test
{
    public static void main(String[] args) {
        //ThreadB b = new ThreadB();
        //b.start();

        Runnable task =()-> System.out.println("Hello task");
        new Thread(task).start();

        for(int i =0;i<5;i++)
        {
            System.out.println("Main...");
        }
    }
}
