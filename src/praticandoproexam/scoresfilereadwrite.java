/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praticandoproexam;

import java.io.FileReader;
import java.util.Scanner;

/**
 *
 * @author Educo
 */
public class scoresfilereadwrite {
    public static void main(String[] args) {
        
        int total = 0;
        int count = 0;
        
        
        try {
        
  
        Scanner myFile = new Scanner(new FileReader("scores.txt"));

        while (myFile.hasNextInt()){
            
            int score = myFile.nextInt();
            
            total += score;
            
            count++;
        }
        System.out.println("scores read "+ count);
        System.out.println("total: " + total);
        myFile.close();
        }catch (Exception e) {
            System.out.println("file access error!");
                
        }
        }
    }
