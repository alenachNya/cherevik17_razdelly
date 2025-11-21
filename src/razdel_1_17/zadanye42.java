/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package razdel_1_17;

/**
 *
 * @author Student
 */
public class zadanye42 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[] prices17 = new int[15];
        System.out.println("42. В массиве хранятся цены на 20 видов товаров. С помощью датчика\n"
                + "случайных чисел заполнить массив целыми значениями, лежащими в диапазоне\n"
                + "от 50 до 700 включительно. Определить цену самого дешевого и самого дорогого\n"
                + "товаров.");
        for (int i17 = 0; i17 < prices17.length; i17++) {
            prices17[i17] = (int) (Math.random() * 651) + 50;
              System.out.print(prices17[i17]+" ");
        }
System.out.println();
        System.out.println("Цены всех товаров");
      

        int min17 = prices17[0];
        int max17 = prices17[0];

        for (int i1_7 = 1; i1_7 < prices17.length; i1_7++) {
            if (prices17[i1_7] < min17) {
                min17 = prices17[i1_7];
            }
            if (prices17[i1_7] > max17) {
                max17 = prices17[i1_7];
            }
        }
        System.out.println("\nРезультат");
        System.out.println("Самая дешевая цена: " + min17);
        System.out.println("Самая дорогая цена: " + max17);
    }
}
