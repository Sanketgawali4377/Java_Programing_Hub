
package polymorphism_java;

public class method_overloading {

    
    public static void main(String[] args) {

        human h = new human();

        h.run();
        h.run(true);
    }
}

class human {

    void run() {
        System.out.println("person is running at speed of 3km/hr");
    }

    void run(boolean isdog_behind) {
        System.out.println("person is running at speed of 5km/hr");
    }
}
