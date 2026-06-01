package ExceptionHandlings;

public class CustomExceptionDemo {
    public static void main(String[] args) {

        try {
            withdraws(1000,500);
        } catch (InsufficientBalance e) {
            e.getMessage();
        }
    }


    public static void withdraws(int balance,int amount)throws InsufficientBalance
    {
        if(balance<amount)
        {
            throw new InsufficientBalance("The balance is : "+balance);
        }else {
            System.out.println("amount withdraw successfully : "+amount);
        }
    }
}


class insufficientBalance extends  Exception{
    public insufficientBalance(String msg)
    {
        super(msg);
    }
}
