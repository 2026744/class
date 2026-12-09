
package praticandoproexam;


import java.util.Scanner;



public class emailpratica {
    public static void main(String[] args) {
        Scanner mykb = new Scanner (System.in);
        
        System.out.println("enter your email pls");
        String email = mykb.nextLine().trim();
        
        int at = email.indexOf("@");
        
        if (!(at == -1)) {
           String user = email.substring(0,at);
           
            System.out.println("hello "+ user.toUpperCase());
        } else {
            System.out.println("invalid email");
        }
        
        
    }
    
}
