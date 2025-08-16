
package javaapplication13;

import java.util.Scanner;

public class JavaApplication13 {

    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int distance, clas;
        float result, discount;
        
        System.out.print("Enter Distance(KM): ");
        distance = input.nextInt();
        
        System.out.print("Enter Class:");
        clas = input.nextInt();
        
        if(clas == 1){
            result = 250 * distance;
            
        if(distance >= 1000){
            discount = result * (float) 0.1;
            result = result - discount;
            
        }
            System.out.println("Total Fare:"+result);
            
        }else if(clas == 2){
            result = 500 * distance;
            
      
        
        if(distance >=1000){
             discount = result * (float) 0.1;
            result = result - discount;
            System.out.println("Total Fare:"+result);
        }
    }
        
    }
    
}
