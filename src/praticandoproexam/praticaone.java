
package praticandoproexam;

import java.util.Scanner;

public class praticaone {
    public static void main(String[] args) {
        Scanner mykb = new Scanner(System.in);
        
        System.out.println("Enter your PPSN");
        String myPPSN = mykb.nextLine();
        
        myPPSN = myPPSN.trim();
        
        if (!(myPPSN.length() < 8 || myPPSN.length() > 9)) {
            String seven = myPPSN.substring(0,7);
            
            String last = myPPSN.substring(7);
            
            if ((seven.matches("[0-9]+")) && last.matches("[a-zA-Z]+")) {
                System.out.println("valid PPSN");
                
            } else {
                System.out.println("invalid ppsn");
            }
            
        }
        
        
    }
    
}
