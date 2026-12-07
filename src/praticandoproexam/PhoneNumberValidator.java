/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package phonenumbervalidator;


import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Ken
 */
public class PhoneNumberValidator {

    /**
     * Program to validate an Irish phone number
     * 
     * rules are:
     *  - must be 10 digits
     *  - must start with 085, 086 or 087
     *  - can include - or space but no other characters
     *  
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //get user inout first; allow for re-prompt using a do loop (must ask once)
        
        String phoneNumber;
        boolean valid = false;  //assume not valid
        Scanner myKB = new Scanner(System.in);
        
        do{
            System.out.println("Please enter your mobile phone number");
            phoneNumber = myKB.nextLine().trim();
            //I have used trim() to get rid of any leading or trailing spaces. Should we change our utility to do this??
            
            // ** The fast way -- if you can work out the RegEx. I think this one is right! ** //
                    Pattern validNum = Pattern.compile("[08][5-7][- ]?\\d{7}$");
                    
                    Matcher myMatcher = validNum.matcher(phoneNumber);
                    
                    if (myMatcher.find()) {
                        
                        System.out.println("Thanks. I will call you in the morning.");
                    }
                    else{
                        System.out.println("Invalid mobile number; you must enter 10 digits beginning with 085, 086 or 087. You may include - or a space,  but not other characters");
                    }
                    //End of fast way //
               
             /**
              *  This code achieves the same thing without having to work out the exact RegEx
              */       
             switch (phoneNumber.length()){
            
                case 10: case 11:
                //potentially valid - could be 10 digits including - or space
                
                    boolean prefixFlag = phoneNumber.startsWith("085") || phoneNumber.startsWith("086") || phoneNumber.startsWith("087");
                    //prefixFlag will be true if any of the prefixs is used
                                       
                    int dashLocation = phoneNumber.indexOf("-");    // a valid location would be -1 or 3
                    int spaceLocation = phoneNumber.indexOf(" ");   //same
                    
                                        
                    if (phoneNumber.length() == 11 && ((dashLocation != 3) && (spaceLocation != 3))){
                        //not valid if the dash or space is not in position 3 (starts counting at 0 ! )
                       
                        System.out.println("Invalid mobile number; you must enter 10 digits. You may include - or a space,  but not other characters");
                    }
                    else if(!prefixFlag){
                        
                        System.out.println("Invalid mobile number; must start with 085, 086 or 087");
                    }
                    else if (phoneNumber.length() == 10 && (!phoneNumber.matches("[0-9]+"))) {
                        //not valid. if it is only 10 long then it must be only numbers
                        System.out.println("Invalid mobile number; you must enter 10 digits. You may include - or a space,  but not other characters");
                    }
                    else if (phoneNumber.length() == 11 && (!phoneNumber.substring(4).matches("[0-9]+"))){
                        //not valid
                        //at this stage I know the - or space must be at position 3, so everything from  4 owards must be a number
                        System.out.println("Invalid mobile number; you must enter 10 digits. You may include - or a space,  but not other characters");
                    }
                    else {
                        //should be valid
                        System.out.println("Thanks. I will call you in the morning.");
                        valid = true;
                        /*
                          LOGIC EXPLAINED
                          I can only get to the else branch if
                          a) the number is 10 long and only digits
                          b) the first 3 are 085, 086 or 087
                           c) the number is 11 long and it has a space or a dash at position 3 and everything after this is a number
                        
                          You will notice that I have similar error messages in several branches
                          I could simplify this by combining branches, but this would make the conditions look very complex, so I did not do this
                        */
                    }
                 break;  
                 
                default:
                //invalid
                System.out.println("Invalid mobile number. You must enter 10 digits");
             }
             
        }while (!valid);
             
    }
    
}
