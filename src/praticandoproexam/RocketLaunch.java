
package rocketlaunch;


import java.util.Scanner;


public class RocketLaunch {


    public static void main(String[] args) {
        
        Scanner myKB = new Scanner(System.in);
        
        
    
        for (int i = 10; i > 0; i--){
            
            System.out.println(i + "...");
           
           
            myKB.nextLine();
        }
    
        
        System.out.println("LAUNCH!!!!!");
        
    }
    
}
