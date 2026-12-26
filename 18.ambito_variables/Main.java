
public class Main {

    public static double calcular_ventas(double venta1, double venta2) {
        return venta1 + venta2;
    }

    public static void calcular_total() {
        double precio1 = 1.2;
        double precio2 = 5.5;

        //System.out.println(precio1);
        System.out.println(precio1 + precio2);
    }

    public static void main(String[] args){
        calcular_total();
        double precio1 = 6.2;
        System.out.println(precio1);

        int edad = 20;
        if(edad > 18){
            int descuento = 10;
        }

        //System.out.println(descuento);
        System.out.println(calcular_ventas(10.2, 15.6));
    }
}

//class Persona {
//
//    String name;
//    int edad;
//
//    public void persona(){
//
//    }
//}