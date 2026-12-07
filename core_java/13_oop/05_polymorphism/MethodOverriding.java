package polymorphism_java;

public class method_overrideing {

    public static void main(String[] args) {

        animal a1 = new human();
        a1.run();

        animal a2 = new tiger();
        a2.run();

        animal a3 = new horse();
        a3.run();
    }
}

abstract class animal {
    abstract void run();
}

class human extends animal {
    @Override
    void run() {
        System.out.println("Human is running");
    }
}

class tiger extends animal {
    @Override
    void run() {
        System.out.println("Tiger is running");
    }
}

class horse extends animal {
    @Override
    void run() {
        System.out.println("Horse is running");
    }
}