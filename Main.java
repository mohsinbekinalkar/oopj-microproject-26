/** Driver class: calls display() with many types to show which version Java picks. */
public class Main {

    public static void main(String[] args) {
        Display d = new Display();

        System.out.println("===== 1. Exact matches =====");
        System.out.println("Argument: int 10");
        d.display(10);
        System.out.println("Argument: double 3.14");
        d.display(3.14);
        System.out.println("Argument: String \"Hello\"");
        d.display("Hello");

        System.out.println();
        System.out.println("===== 2. Widening (no exact match) =====");
        byte b = 5;
        short s = 200;
        char c = 'A';
        long l = 100000L;
        float f = 2.5f;

        System.out.println("Argument: byte 5");
        d.display(b);    // byte -> int
        System.out.println("Argument: short 200");
        d.display(s);    // short -> int
        System.out.println("Argument: char 'A'");
        d.display(c);    // char -> int, so 65 is printed
        System.out.println("Argument: long 100000L");
        d.display(l);    // long cannot narrow to int, so it widens to double
        System.out.println("Argument: float 2.5f");
        d.display(f);    // float -> double

        System.out.println();
        System.out.println("===== 3. Objects =====");
        Student student = new Student("Mohsin", "2BL25CS059");
        Integer wrapped = 50;

        System.out.println("Argument: Student object");
        d.display(student);    // Student is a subclass of Object
        System.out.println("Argument: Integer object 50");
        d.display(wrapped);    // Object is chosen before unboxing to int

        System.out.println();
        System.out.println("===== 4. Edge cases =====");
        System.out.println("Argument: null");
        d.display(null);       // String is more specific than Object
        System.out.println("Argument: (Object) \"Hello\"");
        d.display((Object) "Hello");    // the declared type decides, not the actual type
        System.out.println("Argument: (int) 9.99");
        d.display((int) 9.99);          // explicit cast drops the decimal part
    }
}
