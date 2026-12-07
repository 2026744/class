/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package doorman;

import java.util.Scanner;

/**
 *
 * @author kheal
 */
public class Doorman {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner myKB = new Scanner(System.in);
        
        String userInput;
        int userAge;
        int minAge = 18;
        
        //input must be a number over 18
        
        /* we want the loop to repeat if EITHER
         
           a) the input is not a number at all
           OR
           b) the input is a number < minAge
        */
            
            do{
                System.out.println("ID Please...You must be 18 or older");
                userInput = myKB.nextLine(); //read input as text
            
            } while ( !userInput.matches("[0-9]+")  || ((userAge = Integer.parseInt(userInput)) < minAge));
                
                
        
        
        System.out.println("Welcome to our very expensive night club. Please deposit 1 Kidney");
    }
    
}
