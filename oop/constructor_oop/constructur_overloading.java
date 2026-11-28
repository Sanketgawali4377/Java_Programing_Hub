package oop.constructor_oop;

public class constructur_overloading {

    String owner_name;
    String bankName;
    int accountId;
    int accountBalance;

    void print(){
        System.out.println(owner_name + " , " + bankName + " , " + accountId + " , " + accountBalance + " , ");
    }


    void constructur_overloading(){

    }

    void constructur_overloading(String owner_name){
        this.owner_name = owner_name;
        
    }

    void constructur_overloading(String owner_name,String bankName){
        this.owner_name = owner_name;
        this.bankName = bankName;
        
    }

    void constructur_overloading(String owner_name,String bankName,int accountId){
        this.owner_name = owner_name;
        this.bankName = bankName;
        this.accountId = accountId;
    }

    void constructur_overloading(String owner_name,String bankName,int accountId,int accountBalance){
        this.owner_name = owner_name;
        this.bankName = bankName;
        this.accountId = accountId;
        this.accountBalance = accountBalance;
        
    }
    public static void main(String[] args) {

    constructur_overloading s1 = new constructur_overloading();

    s1.owner_name = "sanket gawali";
    s1.bankName = "bank of india";
    s1.accountId = 101;
    s1.accountBalance = 20000;

    s1.print();
    
        
    }
    
}
