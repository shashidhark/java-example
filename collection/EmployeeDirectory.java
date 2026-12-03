import java.util.ArrayList;
import java.util.List;

public class EmployeeOperations {
    public static void main(String[] args) {
        List<String> employees = new ArrayList<>();

        // 1. Add employee names
        employees.add("Aarav Sharma");
        employees.add("Priya Nair");
        employees.add("Rohan Verma");
        employees.add("Sneha Kulkarni");
        employees.add("Vikram Rao");

        // 2. Remove a specified name
        String nameToRemove = "Rohan Verma";
        boolean isRemoved = employees.remove(nameToRemove);
        System.out.println("Removed '" + nameToRemove + "': " + isRemoved);

        // 3. Search for a name
        String searchName = "Priya Nair";
        if (employees.contains(searchName)) {
            int position = employees.indexOf(searchName);
            System.out.println("Found '" + searchName + "' at index " + position + ".");
        } else {
            System.out.println("'" + searchName + "' not found in the list.");
        }

        // 4. Display all names using an enhanced for loop
        System.out.println("\nCurrent Employee List:");
        for (String employee : employees) {
            System.out.println("- " + employee);
        }
    }
}