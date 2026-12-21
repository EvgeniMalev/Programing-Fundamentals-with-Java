
import java.util.Scanner;

public class MatrixSearch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int rows, cols;
        boolean found = false;

        System.out.print("Въведете брой редове: ");
        rows = input.nextInt();

        System.out.print("Въведете брой колони: ");
        cols = input.nextInt();

        char[][] matrix = new char[rows][cols];

        System.out.println("Въведете символите:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                System.out.print("matrix[" + i + "][" + j + "] = ");
                matrix[i][j] = input.next().charAt(0);
            }
        }

        System.out.print("Въведете символ за търсене: ");
        char search = input.next().charAt(0);

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                if (matrix[i][j] == search) {

                    System.out.println(
                        "Символът е намерен на позиция: [" 
                        + i + "][" + j + "]"
                    );

                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Символът не е намерен!");
        }

        input.close();
    }
}
