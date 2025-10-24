package ExamplesInClass;

public class Example08 {

    public static void main(String[] args) {

        int[][] matrizA = { { 2, 3, 6 }, { 2, 5, 6 } };
        int[][] matrizB = { { 2, 3, 5 }, { 2, 13, 2 } };


        int[][] returnMatrix = sumMatriz(matrizA, matrizB);

        

    }

    public static int[][] sumMatriz(int[][] matrizA, int[][] matrizB) {

        int numFilA = matrizA.length;
        int numColA = matrizA[0].length;

        int numFilB = matrizB.length;
        int numColB = matrizB[0].length;

        if (numFilA != numFilB || numColA != numColB) {
            // Error
            return null;
        }

        int[][] returnMatrix = new int[numFilA][numColA];

        for (int i = 0; i < numFilA; i++) {
            for (int j = 0; j < numColA; i++) {
                returnMatrix[i][j] = matrizA[i][j] + matrizB[i][j];
            }
        }
        return returnMatrix;

    }
}