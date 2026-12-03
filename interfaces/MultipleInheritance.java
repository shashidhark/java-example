// Define the Printable interface
interface Printable {
    void print();
}

// Define the Showable interface
interface Showable {
    void show();
}

// Implement both interfaces in the Document class
class Document implements Printable, Showable {

    
    public void print() {
        System.out.println("Printing the document...");
    }

    
    public void show() {
        System.out.println("Displaying the document on screen...");
    }
}

// Main class to create an object and invoke both methods
public class MultipleInheritance {
    public static void main(String[] args) {
        Document doc = new Document();

        // Invoke both implemented methods
        doc.print();
        doc.show();
    }
}