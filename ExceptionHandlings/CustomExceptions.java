package ExceptionHandlings;

public class CustomExceptions {
    public static void main(String[] args) {
        try {
            Withdraw(1000,1500);
        }
        catch (InsufficientBalance i)
        {
            System.out.println("Exception bal");
        }


    }
    public static void Withdraw(double bal,double amt) throws InsufficientBalance

    {
        if(amt > bal)
        {
            throw new InsufficientBalance("insufficient Balance : Available bal : "+bal + "Requested : "+amt);

        }else {
            System.out.println("Withdraw of anount :" + amt);
        }
    }
}
class InsufficientBalance extends  Exception {

    public InsufficientBalance(String msg)
    {
        super(msg);
    }
}
