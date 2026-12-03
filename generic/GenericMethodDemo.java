public class GenericMethodDemo {

    // 1. Generic static method inside a non-generic class
    public static <T> void printElements(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }


    public static void main(String[] args) {
        Integer[] numbers = {10, 20, 30, 40};
        String[] words = {"Java", "Generics", "Methods"};

        // Type inference automatically determines E as Integer, then String
        System.out.print("Numbers: ");
        printElements(numbers);

        System.out.print("Words: ");
        printElements(words);

    }
}