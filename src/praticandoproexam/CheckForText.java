/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package checkfortext;

import java.util.Scanner;

/**
 *
 * @author kheal
 */
public class CheckForText {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner myKB = new Scanner(System.in);
        String userInput="";
        
        System.out.println("***********VERSION 1 ****** USING .hasNextInt() *********");
        
        System.out.println("WHat is your name? Please enter text only");
        while (myKB.hasNextInt()){
            System.out.println("That is not right ---text only please!");
            userInput = myKB.nextLine(); //this actually removes the 'wrong' input from the "keyboard"
        }
        userInput = myKB.nextLine(); //this gets the 'right' input because the loop is finished
        
         System.out.println("Hello there " + userInput);
         
        // **************************************************************************************************
        
        System.out.println("  **** VERSION 2 *** USING REGEX ***** ");
        
        //repeat loop until I get text 
        do{
            
            System.out.println("WHat is your name? Please enter text only");
            userInput = myKB.nextLine();
            
        } while (!userInput.matches("[a-zA-Z!?., ]+"));
      
        
        System.out.println("Hello there " + userInput);
    }
    
}
