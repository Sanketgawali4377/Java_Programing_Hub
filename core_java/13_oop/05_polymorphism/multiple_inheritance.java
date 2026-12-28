public class multiple_inheritance {

    public static void main(String[] args) {

        c c = new c();
        c.fun1();
        c.fun2();
        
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
