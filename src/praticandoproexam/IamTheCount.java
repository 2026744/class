/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package iamthecount;

import java.util.Scanner;


/**
 *
 * @author Ken
 */
public class IamTheCount {

    /**
     * Simple program to count a number of students
     * 
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        int maxStudents=0 ;
        String userInput;
        
        Scanner myKB = new Scanner(System.in);
        
        //validation loop - keep asking while input does not match a numeric pattern
        do{
            System.out.println("How many students are in this class? Please enter a whole number only");
            userInput = myKB.nextLine();
            
        } while (!userInput.matches("[0-9]+"));
        
        maxStudents = Integer.parseInt(userInput); //this has to work because userInput must be a whole number - otherwise the loop would  keep going
        
        System.out.println("I am the count...I love to count. Let's count students...");
        
        for(int i=1; i<=maxStudents; i++){
            //each time around loop - print out a message with the current counter value
            System.out.println( i + " student! Ah...ah..ah..ah!");
            myKB.nextLine();    //this will create a pause until user presses enter - not needed really
        }
    }
    
}
