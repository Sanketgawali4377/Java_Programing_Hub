package nested_class;

import java.util.*;

public class static_class {

    public static void main(String[] args) {
        

    store outer = new store();


    Scanner sc = new Scanner(System.in);

    System.out.println("Enter Quantity:");
    double quantity = sc.nextDouble();

    store.sells sells = new store.sells(outer,quantity );

        
        System.out.println("Select The Product You Want To Calculate The Revenue");
        System.out.println("1. watter bottal");
        System.out.println("2. beverages");

        System.out.println("Select The Product :");


        int choise = sc.nextInt();

        switch (choise) {
            case 1:

            sells.revenue_water();
            break;

            case 2:
            sells.beverages(); 
            break;
        
            default:
                break;
        }

        sc.close();

    }
 
}

// nested static class
 
class store{

    double water_bottal;
    double beverages;

    int rate_wb = 15;
    int rate_b = 20;

    static class sells{

        store outer;
        double quantity;

        sells(store outer, double quantity) {

            this.outer = outer;
            this.quantity = quantity;
        }
        void revenue_water(){

            System.out.println("revenue of water bottal :");
            System.out.println(outer.rate_wb * quantity);

        }

        void beverages(){

            System.out.println("revenue of beverages :");
            System.out.println(outer.rate_b * quantity);

        }


    }

}
