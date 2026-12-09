
package phonenumbervalidator;


import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class PhoneNumberValidator {

    public static void main(String[] args) {

        String phoneNumber;
        boolean valid = false; 
        Scanner myKB = new Scanner(System.in);
        
        do{
            System.out.println("Please enter your mobile phone number");
            phoneNumber = myKB.nextLine().trim();
                    Pattern validNum = Pattern.compile("[08][5-7][- ]?\\d{7}$");
                    
                    Matcher myMatcher = validNum.matcher(phoneNumber);
                    
                    if (myMatcher.find()) {
                        
                        System.out.println("Thanks. I will call you in the morning.");
                    }
                    else{
                        System.out.println("Invalid mobile number; you must enter 10 digits beginning with 085, 086 or 087. You may include - or a space,  but not other characters");
                    }
     
             switch (phoneNumber.length()){
            
                case 10: case 11:

                
                    boolean prefixFlag = phoneNumber.startsWith("085") || phoneNumber.startsWith("086") || phoneNumber.startsWith("087");

                                       
                    int dashLocation = phoneNumber.indexOf("-");    
                    int spaceLocation = phoneNumber.indexOf(" ");   
                                        
                    if (phoneNumber.length() == 11 && ((dashLocation != 3) && (spaceLocation != 3))){
                    
                       
                        System.out.println("Invalid mobile number; you must enter 10 digits. You may include - or a space,  but not other characters");
                    }
                    else if(!prefixFlag){
                        
                        System.out.println("Invalid mobile number; must start with 085, 086 or 087");
                    }
                    else if (phoneNumber.length() == 10 && (!phoneNumber.matches("[0-9]+"))) {
                    
                        System.out.println("Invalid mobile number; you must enter 10 digits. You may include - or a space,  but not other characters");
                    }
                    else if (phoneNumber.length() == 11 && (!phoneNumber.substring(4).matches("[0-9]+"))){
                    
                        System.out.println("Invalid mobile number; you must enter 10 digits. You may include - or a space,  but not other characters");
                    }
                    else {
                    
                        System.out.println("Thanks. I will call you in the morning.");
                        valid = true;
                    
                    }
                 break;  
                 
                default:
                System.out.println("Invalid mobile number. You must enter 10 digits");
             }
             
        }while (!valid);
             
    }
    
}
