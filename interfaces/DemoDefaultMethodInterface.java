interface DefaultMethodInterface {
    int getNumber();

    default String getString(){
        return "Default string";
    }
}

class TestDefault implements DefaultMethodInterface {
    public int getNumber(){
        return 100;
    }
}

public class DemoDefaultMethodInterface{
    public static void main(){
        TestDefault td = new TestDefault();
        System.out.println(td.getNumber());

        System.out.println(td.getString());
    }
}