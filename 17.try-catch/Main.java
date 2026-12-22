
public class Main {
    public static void main(String[] args){

        int num1 = 10;
        int num2 = 0;

        try {
            int num3 = num1 / num2;

            System.out.println("El numero es :" + num3);
        }catch (ArithmeticException e){
            System.out.println("No se puede divir entre 0");
        } finally {
            System.out.println("Division ejecutada!");
        }

    }
}