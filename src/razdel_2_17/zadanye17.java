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
public class zadanye17 {
       public static void main(String[] args) {
        System.out.println("17. Составить программу для определения номера строки и номера столбца\nпрямоугольной матрицы, на пересечении которых находится наименьший по\nабсолютной величине элемент этой матрицы.");
        int[][] matrix17 = new int[4][5];
        for (int i17 = 0; i17 < 4; i17++) {
            for (int j17 = 0; j17 < 5; j17++) {
                matrix17[i17][j17] = (int)(Math.random() * (10 - (-10) + 1)) - 10;
                System.out.print(matrix17[i17][j17] + " ");
            
            }
            System.out.println();
        }
        int minRow17 = 0;
        int minCol17 = 0;
        int min17 = Math.abs(matrix17[0][0]);
        for (int i1_7 = 0; i1_7 < matrix17.length; i1_7++) {
            for (int j1_7 = 0; j1_7 < matrix17[i1_7].length; j1_7++) {
                int currentAbs17 = Math.abs(matrix17[i1_7][j1_7]);
                if (currentAbs17 < min17) {
                    min17 = currentAbs17;
                    minRow17 = i1_7;
                    minCol17 = j1_7;
                }
            }
        }
        System.out.println("\nНаименьший по абсолютной величине элемент: " + matrix17[minRow17][minCol17]);
        System.out.println("Строка: " + (minRow17 + 1));
        System.out.println("Столбец: " + (minCol17 + 1));
    }
}

