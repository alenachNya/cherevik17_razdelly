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
public class zadanye67 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
int[] a17 = new int[20];
int[] b17 = new int[10];
int[] c17 = new int[15]; 
for (int i17 = 0; i17 < a17.length; i17++){
    a17[i17] = (int)(Math.random()*100) + 1;
    
}
for (int i17 = 0; i17 < b17.length; i17++){
    b17[i17] = (int)(Math.random()*100) + 1;        
}      
 for (int i17 = 0; i17 < c17.length; i17++){
    c17[i17] = (int)(Math.random()*100) + 1;
 }  
 int minA17 = a17[0];
 for (int i_17 = 1; i_17 < a17.length; i_17++){
     if (a17[i_17] < minA17){
         minA17 = a17[i_17];
     }
 }
  int minB17 = b17[0];
 for (int i_17 = 1; i_17 < b17.length; i_17++){
     if (b17[i_17] < minB17){
         minB17 = b17[i_17];
     }
 }
  int minC17 = c17[0];
 for (int i_17 = 1; i_17 < c17.length; i_17++){
     if (c17[i_17] < minC17){
         minC17 = c17[i_17];
     }
 }       
 double average17 = (minA17 + minB17 + minC17) / 3.0;
 System.out.println("Минимальный элемент массива а17: "+ minA17);
  System.out.println("Минимальный элемент массива b17: "+ minB17);
  System.out.println("Минимальный элемент массива c17: "+ minC17);
 System.out.println("Среднее арифмитическое: "+ average17); 
 
    }
}