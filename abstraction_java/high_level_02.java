//using abstract class

package abstraction_java;

class higj_level_02{

    public static void main(String[] args) {
        car fc1 = new fuelcar();
        fc1.start();
        fc1.brack();

        car ec1 = new ecar();
        ec1.start();
        ec1.brack();
    }

}

abstract class car{

    void handbrack(){
        
        System.out.println("applying handbrack");

    }

   abstract void start();
   abstract void brack();


}
class fuelcar extends car{

    void start(){

        System.out.println("fuelcar car is started");

    }
   void brack(){

     System.out.println("fuel car applying brack");

   }
}

class ecar extends car{


    void start(){
        System.out.println("elecctric car is started");
    }

    void brack(){

     System.out.println("electric car applying brack");

   }
}