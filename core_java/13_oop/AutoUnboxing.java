public class AutoUnboxing {

    public static void main(String[] args) {
        
        int x = 10;
        Integer y = x;  //autoboxing


        System.out.println(y);  //unboxing

        Integer a = 20;
        int b = a;  //unboxing

        System.out.println(b);
    }
    
}
