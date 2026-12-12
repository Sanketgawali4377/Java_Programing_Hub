package nested_class;

public class static_class_02 {

    public static void main(String[] args) {

        BankAccount bank = new BankAccount();
        bank.computeIntrest(7000);


        
    }
    
}

class BankAccount{
    private static double calculateYearly(double principle,double rate){
        return principle * rate;
    }
    public double computeIntrest(double principle){

        System.out.println(BankAccount.calculateYearly(principle, 0.9));
        return BankAccount.calculateYearly(principle, 0.9);
    }


}