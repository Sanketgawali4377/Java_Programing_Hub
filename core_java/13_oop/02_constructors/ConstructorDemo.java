
public class ConstructorDemo {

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

        ConstructorDemo c1 = new ConstructorDemo();   //dynamic memory allocation
        
        c1.name = "sanket";
        c1.rollNo = 30;
        c1.age = 18;
        c1.college = "MCOERC";

        ConstructorDemo c2 = new ConstructorDemo();

        c2.name = "dhanashree";
        c2.rollNo = 39;
        c2.age = 20;
        c2.college = "MCOERC";

        ConstructorDemo c4 = new ConstructorDemo();
        
        c1.uplodeAssingnment();   
        c2.payfees();
        c1.print();
        c2.print();
        c4.print();   //null values
    }
}
