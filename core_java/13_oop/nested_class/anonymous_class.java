package nested_class;

public class anonymous_class {

    public static void main(String[] args) {

        //annonymous
        //rule we can make anything excluding constructor

        random out = new random(){
            @Override
            void fun(){
                sports();

                System.out.println("hey");
            }

            void sports(){
                System.out.println("i am playing cricket");
            }
        };

        out.fun();
        
    }
    
}

class random{

    void fun(){
        System.out.println("hello");
    }

}