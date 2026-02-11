// Write a java program to take a 2D array (matrix) as input from the user and display the sum
// of the diagonal elements of the matrix.


public class SumDigonal {
    public static void main(String[] args) {
        int rows = 3;
        int columns = 3;
        int[][] matrix = new int[rows][columns];
        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < columns; j++) {
                matrix[i][j] = (i + 1) * (j + 1);
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        int sumDiagonal = 0;
        for(int i = 0; i < rows; i++) {
            sumDiagonal += matrix[i][i];
        }
        System.out.println("Sum of diagonal elements: " + sumDiagonal);
    }
}
