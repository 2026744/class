
package wholenamev2;

import java.util.Scanner;


public class WholeNamev2 {

   
    public static void main(String[] args) {
    
        Scanner myKB = new Scanner(System.in);
        
        String userName;
        
        System.out.println("Please enter your whole name");
        
        userName = myKB.nextLine().trim();
       
        int locationOfSpace = userName.indexOf(" ");
       

        if(locationOfSpace > 1){
            
        
            
            String firstname = userName.substring(0, locationOfSpace);
            
            System.out.println("Hello " + firstname);
            
            String surname = userName.substring(locationOfSpace+1);
            
            System.out.println("Your surname is: " + surname);
            
        }else {
        
            System.out.println("That is not your whole name");
        }
        
        
    }
    
}
