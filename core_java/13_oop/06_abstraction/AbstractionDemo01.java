package abstraction_java;


//using interface
public class AbstractionDemo01 {

    public static void main(String[] args) {

        flyable fp1 = new plane();
        fp1.fly();
        fp1.takeoff();
        fp1.land();


        flyable fb1 = new birdfly();

        fb1.fly();
        fb1.takeoff();
        fb1.land();

    }
    
}


interface flyable{

    void fly();
    void takeoff();
    void land();

}
class birdfly implements flyable{



    @Override 
    public void takeoff(){
    System.out.println("bird is going to fly");
    }


    @Override 
    public void land(){
        System.out.println("bird is has landed");
    }

    @Override 
    public void fly(){
        System.out.println("bired is flyng");
    }

}


class plane implements flyable{

    @Override 
    public void fly(){
        System.out.println("plane is flyng");
    }

    @Override 
    public void takeoff(){
        System.out.println("flight taking off");
    }

    @Override 
    public void land(){
        System.out.println("flight is landed");
    }




    }

