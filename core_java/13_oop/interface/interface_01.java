public class interface_01 {

    public static void main(String[] args) {

        student s1 = new student();
        s1.walk();
        
    }
}

interface walking{

 void walk();

}
abstract class human implements walking{

    //if we dont want to give functionality here then declare it abstract

    abstract public void walk();

}

class student extends human{

    @Override
    public void walk(){
        
        System.out.println("student is walking");

    }
}
