package nested_class;

public class inner_class {

    public static void main(String[] args) {

        //step one
        outer out = new outer();

        //step two
        outer.inner inner = out.new inner();


        //Use Only When Refference Of Outer Veriable Is Not Needed
        //outer.inner inner = new outer().new inner();

        inner.fun();
        
    }
    
}

class outer{

    class inner{

        void fun(){

            System.out.println("inner nested clss");
        }


    }
}
