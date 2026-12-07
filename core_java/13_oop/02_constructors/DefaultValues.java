package oop.constructor_oop;

class Student {
    String name; int age; boolean passed; double marks;
}

public class default_values {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.name);    // null
        System.out.println(s.age);     // 0
        System.out.println(s.passed);  // false
        System.out.println(s.marks);   // 0.0

        @SuppressWarnings("unused")
        int x;
        // System.out.println(x);   // uncomment: compile error
    }
}