
public class Main {
    public static void main(String[] args){

        int[][] notas = {
                {2,3,4},
                {4,3,1},
                {1,3,2}
        };

        notas[0][1] = 5;
        notas[2][2] = 3;

        //int [][] ventas = new int[3][4];

        for(int i = 0; i < notas.length; i++){
            System.out.println("Estudiante " + (i + 1));
            for (int j = 0; j < notas[i].length; j++){
                System.out.println("Asignatura " + (j + 1) + " : " + notas[i][j]);
            }
        }
    }
}