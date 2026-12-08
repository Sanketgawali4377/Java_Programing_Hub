
public class ConstructorOverloading {

    String owner_name;
    String bankName;
    int accountId;
    int accountBalance;

    void print(){
        System.out.println(owner_name + " , " + bankName + " , " + accountId + " , " + accountBalance + " , ");
    }


    ConstructorOverloading(){

    }

    ConstructorOverloading(String owner_name){
        this.owner_name = owner_name;
        
    }

    ConstructorOverloading(String owner_name,String bankName){
        this.owner_name = owner_name;
        this.bankName = bankName;
        
    }

    ConstructorOverloading(String owner_name,String bankName,int accountId){
        this.owner_name = owner_name;
        this.bankName = bankName;
        this.accountId = accountId;
    }

    ConstructorOverloading(String owner_name,String bankName,int accountId,int accountBalance){
        this.owner_name = owner_name;
        this.bankName = bankName;
        this.accountId = accountId;
        this.accountBalance = accountBalance;
        
    }
    public static void main(String[] args) {

    ConstructorOverloading s1 = new ConstructorOverloading();

    s1.owner_name = "sanket gawali";
    s1.bankName = "bank of india";
    s1.accountId = 101;
    s1.accountBalance = 20000;

    s1.print();
    
        
    }
    
}
