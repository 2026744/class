/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package wholenamev2;

import java.util.Scanner;

/**
 *
 * @author kheal
 */
public class WholeNamev2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner myKB = new Scanner(System.in);
        
        String userName;
        
        System.out.println("Please enter your whole name");
        
        userName = myKB.nextLine().trim(); //get inut and get rid of extra spaces
       
        int locationOfSpace = userName.indexOf(" "); //find out where the space is
       
        //to be a possible name, there has to be 2 characters before the space
        //so the space must be position 2 or higher
        // remember - position 0 is the first character!
        if(locationOfSpace > 1){
            
            //might be a real name
            
            String firstname = userName.substring(0, locationOfSpace); //everthng up to but NOT including space
            
            System.out.println("Hello " + firstname);
            
            String surname = userName.substring(locationOfSpace+1); // everything after the space but not the space itself
            
            System.out.println("Your surname is: " + surname);
            
        }else {
            // not a real name
            System.out.println("That is not your whole name");
        }
        
        
    }
    
}
