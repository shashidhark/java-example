// Generic class using type parameter T
class Gen<T> {
    T ob;

    Gen(T o) {
        ob = o;
    }

    T getOb() {
        return ob;
    }

    void showType() {
        System.out.println("Type of T is " + ob.getClass().getName());
    }
}

public class GenDemo {
    public static void main(String[] args) {
        // Create Gen<Integer> object
        Gen<Integer> iOb = new Gen<>(88);
        iOb.showType();

        // No cast needed! Compiler knows getOb() returns Integer
        int v = iOb.getOb();
        System.out.println("value: " + v);
        System.out.println();

        // Create Gen<String> object
        Gen<String> strOb = new Gen<>("Generics Test");
        strOb.showType();

        // No cast needed! Compiler knows getOb() returns String
        String str = strOb.getOb();
        System.out.println("value: " + str);

        // COMPILE-TIME ERROR: Incompatible types!
        // Uncommenting the line below prevents the program from compiling:
        // iOb = strOb;
    }
}