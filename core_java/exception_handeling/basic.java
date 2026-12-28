package core_java.exception_handeling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class basic {

    public static void main(String[] args) {


    demo d = new demo();    
    Scanner sc = new Scanner(System.in);

    try{
        System.out.print("Enter two numbers: "); 
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(d.demo1(a,b));

    }
    catch(ArithmeticException e){

        System.out.println(e.getMessage());
    }
    catch(InputMismatchException e){

        System.out.println("Invalid input: please enter whole numbers only");
        
    }
    finally{
        System.out.println("Program ended");
    }

    sc.close();

    }
    
}
class demo{   


    int demo1(int a,int b){

        return ( a / b);

    }
    
}

