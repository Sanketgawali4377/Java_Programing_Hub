package oop.constructor_oop;

public class demo1 {

        String name;     //behavior(instance of variable)
        int age;
        int rollNo;
        String college; 

        void uplodeAssingnment(){      //behavior(instance of method)
            System.out.println("assingnment is uploaded");
        }


        void payfees(){
            System.out.println("fees are payed");
        }


        void print(){
            System.out.println(name + ", " + age + ", " + rollNo + ", " + college);
        }


    public static void main(String[] args) {

        demo1 c1 = new demo1();   //dynamic memory allocation
        
        c1.name = "sanket";
        c1.rollNo = 30;
        c1.age = 18;
        c1.college = "MCOERC";

        demo1 c2 = new demo1();

        c2.name = "dhanashree";
        c2.rollNo = 39;
        c2.age = 20;
        c2.college = "MCOERC";

        demo1 c4 = new demo1();
        
        c1.uplodeAssingnment();   
        c2.payfees();
        c1.print();
        c2.print();
        c4.print();   //null values
    }
}
