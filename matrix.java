// write a java program to take a 2D array (matrix) as input from the user and display the matrix. 


import java.util.Scanner;
public class matrix {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter number of columns: ");
        int columns = scanner.nextInt();
        int[][] matrix = new int[rows][columns];
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < columns; j++) {
                matrix[i][j] = (i + 1) * (j + 1);
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
}
