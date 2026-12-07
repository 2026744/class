/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package beingirish;

import java.util.Scanner;

/**
 *
 * @author Ken
 */
public class BeingIrish {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // program to convert some persons name into an Irish name
        
        String userInput = ""; //assume user has entered nothing
              
       
        Scanner myKB = new Scanner(System.in);
        System.out.println("Please enter your name in the format <<firstname>> <<surname>>");
        userInput = myKB.nextLine().trim();    //get user input
        
        if( userInput.contains(" ")){
            //user Input *must* contain a space
        
            String firstname = userInput.substring(0, userInput.indexOf(" "));
            String surname = userInput.substring(userInput.indexOf(" ")+1); //add one because I don't want the space
        
            //check name length to see if they are big or young :)
            //note that I used an if here because thre are only 2 options
            if (firstname.length() == 8){
            
                firstname = firstname + "-Mór";
            }
            else {
                //not 8 letters long, must be óg
                firstname = firstname + "-óg";
            }
        
            switch (firstname.toUpperCase().charAt(0)) {
                //this converts firstname to uppercase and then isolates the first character
            
                case 'F' -> {   //first letter is an F
                
                    firstname = firstname + " Séan";
                }
                
                case 'A', 'E', 'I', 'O', 'U' -> { //first letter is a vowel - note this is how we show a logical 'OR' in a case statement
                
                    firstname = "Padraig";  //could use Maire here - this will replace any previous name
                
                }
                
                default -> {
                    //nothing needed here - I could have left it out but have included it for completeness
                }
                    
            }
        
            //now do something based on first letter of surname
            switch (surname.toUpperCase().charAt(0)){
            
                case 'A', 'E','I', 'O', 'U' -> {//first letter is a vowel
                    // a vowel
                    surname = "Mc" + surname;
                }
                
                default -> {
                    //must be a consonant
                    surname = "O'" + surname;
                }
            }
            
        
            System.out.println("Welcome to Ireland.  From now on you shall be known as " + firstname + " " + surname);
    }
    else{
         //the user input did not contain a space
         System.out.println("That was not a valid name.");
    } 
        
    }
    
}
