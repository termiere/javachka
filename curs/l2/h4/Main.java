package l2.h4;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int maxWidth = random.nextInt(10) + 1;
        int maxHeight = random.nextInt(10) + 1;
        
        // рандом
        int[][] matrix = new int[maxHeight][maxWidth];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = random.nextInt(10) + 1;
            }
        }

        // ворд
        // int[][] matrix = {
        //     {114, 112 ,148  ,83 ,204  ,22 ,125,  31},
        //     {192, 231 ,245 ,128  ,63 ,246 ,139,  17},
        //     {61, 128 ,224  ,45  ,91  ,57 ,239,  34},
        //     {219, 237 ,167 ,191 ,236 ,146 ,144, 117},
        //     {35, 199 ,102 ,124 ,208 ,195  ,21, 147},
        //     {52, 229 ,126  ,32  ,24 ,145  ,19,  39},
        //     {107,  43 ,190  ,43  ,47 ,172  ,18,  19},
        //     {62, 221   ,6 ,208 ,241 ,198 ,187,  85},
        // };
    
        int[][] reversedMatrix = reverseMatrix(matrix);
        
        System.out.println("Дана следующая матрица:");
        printMatrix(matrix);
        System.out.println("Вывод:");
        printMatrix(reversedMatrix);
    }

    private static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length ; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static int[][] reverseMatrix(int[][] matrix) {
        int[][] reversedMatrix = new int[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                reversedMatrix[j][matrix.length - 1 - i] = matrix[i][j];
            }
        }
        return reversedMatrix;
    }
}
