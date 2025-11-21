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
public class zadanie17 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int[] array17 = new int[8];
        System.out.println("Задание 17. Заполнить массив А[1..8] числами, вводимыми с клавиатуры. Найти среднее\n" +
"арифметическое положительных элементов.");
        
        for (int i17 = 0; i17 < array17.length; i17++) {
        array17[i17]=(int) (Math.random()*200 - 100);
         System.out.print(array17[i17]+" ");
         int sum17 = 0;
         int count17 = 0;   
            
         for (int i1_7 = 0; i1_7 <8; i1_7++){
            if (array17[i1_7] > 0){
                sum17 += array17[i1_7];
                count17++;
                
            }
        }
         
        if (count17 > 0) {
            int average17 = (int) sum17 / count17;
            System.out.println("Среднее арифмитическое положительных элементов:" + average17);
        } else {
            System.out.println("В массиве нет положительных элементов");
        }
        }
        }
        
        
            
            }   
            
            
            
            
           
    
    

