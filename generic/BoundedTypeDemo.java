// Generic class bounded to Number and its subclasses
class NumberAnalyzer<T extends Number> {
    private T[] values;

    NumberAnalyzer(T[] values) {
        this.values = values;
    }

    // Safe to call doubleValue() because T is guaranteed to be a Number
    double calculateAverage() {
        double total = 0.0;
        for (T val : values) {
            total += val.doubleValue();
        }
        return total / values.length;
    }
}

public class BoundedTypeDemo {
    public static void main(String[] args) {
        // 1. Valid: Integer extends Number
        Integer[] intValues = {1, 2, 3, 4, 5};
        NumberAnalyzer<Integer> intAnalyzer = new NumberAnalyzer<>(intValues);
        System.out.println("Integer average is " + intAnalyzer.calculateAverage());

        // 2. Valid: Double extends Number
        Double[] doubleValues = {1.1, 2.2, 3.3, 4.4, 5.5};
        NumberAnalyzer<Double> doubleAnalyzer = new NumberAnalyzer<>(doubleValues);
        System.out.println("Double average is " + doubleAnalyzer.calculateAverage());

        // 3. Invalid: String does not extend Number (causes compile-time error)
        // String[] textValues = {"1", "2", "3"};
        // NumberAnalyzer<String> textAnalyzer = new NumberAnalyzer<>(textValues);
    }
}