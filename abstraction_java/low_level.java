package abstraction_java;

public class low_level {

    public static void main(String[] args) {

        car fc1 = new fuelcar();

        fc1.start();
        fc1.accelerate();
        fc1.brack();

        car ec1 = new ecar();

        ec1.start();
        ec1.accelerate();
        ec1.brack();
    }
    
}

abstract class car{

    void start(){
        System.out.println("car is started");
    }

    abstract void accelerate();
    abstract void brack();

}

class fuelcar extends car{

    void accelerate(){

        System.out.println("fuelcar is accelerating at the speed of 20km/hr");


    }

    void brack(){

        System.out.println("fuelcar started applying brack");
    }
}

class ecar extends car{
    void accelerate(){

        System.out.println("electric car is accelerating at the speed of 30 km/hr");


    }

    void brack(){

        System.out.println("electric car started applying brack");
    }
}
