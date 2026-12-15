package nested_class;

import java.util.Objects;

public class object_class {

    public static void main(String[] args) {

        demo a = new demo("sanket", 18);
        demo b = new demo("sanket", 18);
        demo c = new demo("aditya",19);

        System.out.println(a.equals(b));

        //give same code
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());

        //give different code
        System.out.println(c.hashCode());
        
        
    }
    
}

class demo {

    String name;
    int age;


    demo(String name, int age) {
        this.name = name;
        this.age = age;
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
    
        demo other = (demo) obj;
        return age == other.age && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

}


