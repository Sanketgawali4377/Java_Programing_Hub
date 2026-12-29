public class dynamic_dispatch {


    public static void main(String[] args) {

        //dynamic dispatch
        
        payment p1 = new creditcard();
        p1.payment_method();

        payment p2 = new debitcard();
        p2.payment_method();

    }
    
}

interface payment {

    void payment_method();

}
class creditcard implements payment{

    @Override
    public void payment_method(){

            System.out.println("paying via credit card");

    }
    }

    class debitcard implements payment{

    @Override
    public void payment_method(){

            System.out.println("paying via debit card");

    }

}
