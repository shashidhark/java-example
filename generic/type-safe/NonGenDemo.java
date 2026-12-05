// Non-generic class using Object
class NonGen {
    Object ob;

    NonGen(Object o) {
        ob = o;
    }

    Object getOb() {
        return ob;
    }

    void showType() {
        System.out.println("Type of ob is " + ob.getClass().getName());
    }
}

public class NonGenDemo {
    public static void main(String[] args) {
        // Create NonGen object for an Integer
        NonGen iOb = new NonGen(88);
        iOb.showType();

        // Explicit cast is required
        int v = (Integer) iOb.getOb();
        System.out.println("value: " + v);
        System.out.println();

        // Create NonGen object for a String
        NonGen strOb = new NonGen("Non-Generics Test");
        strOb.showType();

        // Explicit cast is required
        String str = (String) strOb.getOb();
        System.out.println("value: " + str);
        System.out.println();

        // Compiles cleanly, but conceptually wrong!
        iOb = strOb;

        // RUNTIME CRASH: java.lang.ClassCastException: String cannot be cast to Integer
        v = (Integer) iOb.getOb();
    }
}