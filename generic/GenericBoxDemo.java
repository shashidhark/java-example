// A generic container class using type parameter T
class Box<T> {
    private T item;

    Box(T item) {
        this.item = item;
    }

    T getItem() {
        return item;
    }

    void displayType() {
        System.out.println("Type of T is " + item.getClass().getName());
    }
}

class NonGen {
    private Object item;

    NonGen(Object item) {
        this.item = item;
    }

    Object getItem() {
        return item;
    }

    void displayType() {
        System.out.println("Type of T is " + item.getClass().getName());
    }
}


public class GenericBoxDemo {
    public static void main(String[] args) {
        // 1. Instantiate Box for Integer (uses autoboxing for 88)
        Box<Integer> intBox = new Box<>(88);
        //Box<String> strBox = new Box<>("Hello");
        intBox.displayType();
        //intBox = strBox;
        // No explicit cast needed; auto-unboxes to primitive int
        int number = intBox.getItem();
        System.out.println("value: " + number);

        System.out.println();

        // 2. Reuse the exact same Box class for String
        Box<String> textBox = new Box<>("Generics Test");
        textBox.displayType();

        // Direct assignment without casting
        String text = textBox.getItem();
        System.out.println("value: " + text);

        // NonGen ng = new NonGen(12);
        // NonGen ngs = new NonGen("Str");
        
        // System.out.println(">>" + ng.getItem());
        // System.out.println(">>" + ngs.getItem());
    }
}