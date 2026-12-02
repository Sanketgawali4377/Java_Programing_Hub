package oop.constructor_oop;

public class constructur_chaining {

    String owner_name;
    String bankName;
    int accountId;
    int accountBalance;

    void print(){
        System.out.println(owner_name + " , " + bankName + " , " + accountId + " , " + accountBalance + " , ");
    }


    constructur_chaining(){
        this(null, null, 0, 0);
    }

    constructur_chaining(String owner_name){
        this(owner_name,null,0,0);
    }

    constructur_chaining(String owner_name,String bankName,int accountId,int accountBalance){
        this.owner_name = owner_name;
        this.bankName = bankName;
        this.accountId = accountId;
        this.accountBalance = accountBalance;
        
    }
    public static void main(String[] args) {

        constructur_chaining s1 = new constructur_chaining(
                "sanket gawali", "bank of india", 101, 20000);
        s1.print();
    }
    
}

