package AdvanceMultithreading;

@FunctionalInterface
public interface Addition {

    int add(int a,int b,int c);


    //void sum();
}

class Test1
{
    public static void main(String[] args) {
        Addition A = ((a, b, c) -> a+b+c );
        System.out.println(A.add(5,5,5));

    }
}

