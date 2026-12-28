
import java.util.Scanner;

public class MatrixTrace {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Въведете размер на матрицата N: ");
        int n = scanner.nextInt();

        int[][] matrix = new int[n][n];

        System.out.println("Въведете елементите:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("A[" + i + "][" + j + "] = ");
                matrix[i][j] = scanner.nextInt();
            }
        }

        int trace = 0;

        for (int i = 0; i < n; i++) {
            trace += matrix[i][i];
        }

        System.out.println("\nВъведената матрица е:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nСледата на матрицата е: " + trace);

        scanner.close();
    }
}
