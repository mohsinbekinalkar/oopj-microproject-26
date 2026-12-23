/**
 * Four methods with the same name, display(), but different parameter types.
 * The compiler chooses one of them by looking at the type of the argument.
 */
public class Display {

    public void display(int value) {
        System.out.println("  display(int)    called, value = " + value);
    }

    public void display(double value) {
        System.out.println("  display(double) called, value = " + value);
    }

    public void display(String value) {
        System.out.println("  display(String) called, value = " + value);
    }

    public void display(Object value) {
        System.out.println("  display(Object) called, value = " + value);
    }
}
