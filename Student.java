/** A simple object used to show what happens when an object is passed to display(). */
public class Student {
    private final String name;
    private final String usn;

    public Student(String name, String usn) {
        this.name = name;
        this.usn = usn;
    }

    /** Called automatically when a Student is printed. */
    @Override
    public String toString() {
        return name + " (" + usn + ")";
    }
}
