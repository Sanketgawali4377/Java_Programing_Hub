//using abstract class


class higj_level_02{

    public static void main(String[] args) {
        car fc1 = new fuelcar();
        fc1.start();
        fc1.brake();

        car ec1 = new ecar();
        ec1.start();
        ec1.brake();
    }

}

abstract class car{

    void handbrake(){
        
        System.out.println("applying handbrake");

    }

   abstract void start();
   abstract void brake();


}
class fuelcar extends car{

    void start(){

        System.out.println("fuelcar car is started");

    }
   void brake(){

     System.out.println("fuel car applying brake");

   }
}

class ecar extends car{


    void start(){
        System.out.println("electric car is started");
    }

    void brake(){

     System.out.println("electric car applying brake");

   }
}
