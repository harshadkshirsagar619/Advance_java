package AdvanceMultithreading;

// Lambda Expressions in run method

public class ThreadA {
    public static void main(String[] args) {

        Runnable task = ()->{
            for(int i = 0;i<5;i++)
            {
                System.out.println(Thread.currentThread().getName());
            }
        };

        new Thread(task).start();

        for (int i =0;i<5;i++)
        {
            System.out.println("Main Thread : "+Thread.currentThread().getName());
        }

    }
}
