public class  Exc1 {
    static void divideByZero() throws Exception{
        System.out.println("Before executing / by zero statement");
          int d = 0;
          int a = 42 / d;  
          System.out.println("After executing / by zero");
    }

    public static void main(){
      try {
        Exc1.divideByZero();
      } catch(Exception e) {
        System.out.println("Devide by zero exception caught here!!");
      }
        System.out.println("After method");
    }
}
