
public class SuperKeyword{

    public static void main(String[] args) {


        engineeringStudent es1 = new engineeringStudent("sanket gawali", 18,"mcoerc", "computer engineering");
        // es1.name = "sanket gawali";
        // es1.age = 18;
        // es1.college = "mcoerc";
        // es1.branch = "computer engineering";
        es1.print();
    
    }
}
class student{
    String name;
    int age;

    student(String name , int age){

        this.name = name;
        this.age =age;
    }

    student(){

    }

    void print(){
        System.out.print(name + " , " + age + " , ");

    }
}
class engineeringStudent extends student{
    String college;
    String branch;


    engineeringStudent(String name, int age, String college ,String branch){

    super(name ,age );


        this.college = college;
        this.branch = branch;
    }

    engineeringStudent(){

    }

    void print(){

        super.print();
        System.out.print(college + " , " + branch);

    }
}








