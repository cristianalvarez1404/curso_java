
public class Main {
    public static void main(String[] args){

        int[] ventas = {100,200,300,400,500};

//        for(int i = 0; i < ventas.length; i++){
//            System.out.println(ventas[i]);
//            if(ventas[i] == 300){
//                System.out.println("Valor encontrado = 300");
//                break;
//            }
//        }

        int[] notas = {4,5,0,3,2,0,1,2,0};

        for(int j = 0; j < notas.length; j++){
            if(notas[j] == 0){
                continue;
            }
            System.out.println("Nota: " + notas[j]);
        }


    }
}