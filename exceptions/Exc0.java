public class  Exc0 {
    public static void main(){
        int d = 0;
        System.out.println(">>");
        try{
            int a = 42 / d;
        } catch(Exception e){
            System.out.println("Error > " + e.toString());
        }
        System.out.println("1>>");

        System.out.println(">>");
    }
}