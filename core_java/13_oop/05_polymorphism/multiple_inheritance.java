public class interface_inheritance {

    public static void main(String[] args) {
        
    }
    
}

interface a {

    void fun1();

}


interface b{

    void fun2();
}

class c implements a, b {
    @Override
    public void fun1(){
        System.out.println("interface inheritance demo1");
    }

    
    @Override
    public void fun2(){
        System.out.println("interface inheritance demo2");
    }
    
    
}
