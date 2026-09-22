// abstraction
abstract class AbstractClass {
    // go to Encapsulation
    protected String protectedField = "inherited value";

    public abstract void abstractMethod();
}

public class ClassPractice2 extends AbstractClass {
    // fields
    String classMember = "field value here";

    // global variable
    int globalVariable = 10;

    // overriding
    @Override 
    public void abstractMethod() {
        System.out.println("Overriden method");
    }

    // default constructor
    ClassPractice2() {
        System.out.println("A constructor was called");
    }

    // parameterized constructor
    ClassPractice2(String temp) {
        System.out.println("A constructor was called with a prameter of " + temp);
    }

    // method overloading
    void method(int num) { System.out.println("first method"); }
    void method(long num) { System.out.println("second method"); }

    // static method
    static void staticMethod() {
        System.out.println("this is a static method");
    }

    // driver method
    public static void main() {
        // local variables
        // instatiation
        ClassPractice2 yes = new ClassPractice2();
        ClassPractice2 no = new ClassPractice2("Yes");

        // method calling
        yes.method(0);
        yes.method(0L);

        // field calling
        System.out.println(yes.classMember);
    }
}

class Encapsulation extends AbstractClass {
    // has access to protected values due to inheritance
    @Override 
    public void abstractMethod() {
        protectedField = "inherited";
    }

    // private variables
    private String privateString;
    private int privateInt;
    private boolean privateBool;

    // setter methods
    public void setString(String newString) {
        this.privateString = newString;
    }
    public void setInt(int newInt) {
        this.privateInt = newInt;
    }
    public void setBool(boolean newBool) {
        this.privateBool = newBool;
    }

    // getter methods
    public String getString() {
        return this.privateString;
    }
    public int getInt() {
        return this.privateInt;
    }
    public boolean getBool() {
        return this.privateBool;
    }
}