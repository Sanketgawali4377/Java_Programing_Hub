public class dynamic_dispatch {


    public static void main(String[] args) {

        //dynamic dispatch
        
        payment p1 = new craditcard();
        p1.payment_method();

        payment p2 = new debitcard();
        p2.payment_method();

    }
    
}

interface payment {

    void payment_method();

}
class craditcard implements payment{

    @Override
    public void payment_method(){

            System.out.println("paying via cradit card");

    }
    }

    class debitcard implements payment{

    @Override
    public void payment_method(){

            System.out.println("paying via debit card");

    }

}
