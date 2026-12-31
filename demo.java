
public class demo {
    public static void main(String[] args) {
        Student s = new Teacher();
        s.performance();
        s.mark();
    }
}

abstract class Student {
    abstract void performance();

    void mark() {
        System.out.println("based on performance");
    }
}

class Teacher extends Student {
    void performance() {
        System.out.println("based on mark");
    }

    void attendance() {
        System.out.println("good");
    }
}