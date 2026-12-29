package nested_class;

public class static_class_02 {

    public static void main(String[] args) {

        BankAccount bank = new BankAccount();
        bank.computeInterest(7000);


        
    }
    
}

class BankAccount{
    private static double calculateYearly(double principal,double rate){
        return principal * rate;
    }
    public double computeInterest(double principal){

        System.out.println(BankAccount.calculateYearly(principal, 0.9));
        return BankAccount.calculateYearly(principal, 0.9);
    }


}