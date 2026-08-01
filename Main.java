class Main {
    public static void main(String [] args) {
        Student st1 = new Student();
        Student st2 = new Student(1, "Tessa");
        Student st3 = new Student(2, "Sally", 10000.0f);

        System.out.println(st1.name + " " + st1.id + " " + st1.stipend);
        System.out.println(st2.name + " " + st2.id + " " + st2.stipend);
        System.out.println(st3.name + " " + st3.id + " " + st3.stipend);

        Prefects pft1 = new Prefects();
        pft1.say_hello();
        st1.say_hello();
    }
}

class Student {
    int id;
    String name;
    float stipend;
    Student() {} // method overloading
    Student(int id, String name) { // method overloading
        this.id = id;
        this.name = name;
    }
    Student(int id, String name, float stipend) { // method overloading
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }
    void say_hello() { // method overriding
        System.out.println("Hello from Student class");
    }
}

class Prefects extends Student{
    @Override
    void say_hello() { // method overriding
        System.out.println("Hello from Prefects class");
    }
}