/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package razdel_2_17;

/**
 *
 * @author Eveekil
 */
public class zadanye42a {
    public static void main(String[] args) {
        System.out.println("42. Сформировать матрицу вида:");
        int[][] matrix17 = new int[5][5];
        for (int i17 = 0; i17 < 5; i17++) {
            for (int j17 = 0; j17 < 5; j17++) {
                if (i17 + j17 == 5 - 1) {
                    matrix17[i17][j17] = i17 + 1;
                } else {
                    matrix17[i17][j17] = 0;
                }
            }
        }
        System.out.println("Матрица вида:");
        printMatrix(matrix17);
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%2d ", matrix[i][j]);
            }
            System.out.println();
        }
    }
}
