package oop.constructor_oop;

public class SuperKeyword{

    public static void main(String[] args) {


        enginneringStudent es1 = new enginneringStudent("sanket gawali", 18,"mcoerc", "computer engginering");
        // es1.name = "sanket gawali";
        // es1.age = 18;
        // es1.college = "mcoerc";
        // es1.branch = "computer enginneing";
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
class enginneringStudent extends student{
    String college;
    String branch;


    enginneringStudent(String name, int age, String college ,String branch){

    super(name ,age );


        this.college = college;
        this.branch = branch;
    }

    enginneringStudent(){

    }

    void print(){

        super.print();
        System.out.print(college + " , " + branch);

    }
}








