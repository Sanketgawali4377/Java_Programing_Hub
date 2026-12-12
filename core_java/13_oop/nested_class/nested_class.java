package nested_class;


public class nested_class {

    public static void main(String[] args) {

        //recommended
        //step 1: Outer Object

        Outer out = new Outer();

        //step 2: Inner Object
        Outer.Inner inner = out.new Inner(); 
        inner.fun();

        //Outer.Inner inner = new Outer().new Inner();

        //Use Only Whan The Object Of Outer Class Is Not Needed  

        
    }
    
}
class Outer{

    class Inner{


        void fun(){
            System.out.println("Learning The Syntax Of Object Creation When class IS Nested");
        }




    }
}
