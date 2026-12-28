
public class interface_inheritance {

    public static void main(String[] args) {
        



    }
    
}
interface animal{
    void walk();
}

interface dog extends animal{
    void bark();
}

class streetdog implements dog{

    @Override
    public void walk(){

        System.out.println("dog is walking");
    }

    @Override
    public void bark(){

        System.out.println("dog is barking");
    }


}
