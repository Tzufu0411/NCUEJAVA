/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package s1561117_1_quiz_ch5;
import java.util.Scanner;
/**
 *
 * @author ccuser
 */
public class S1561117_1_quiz_ch5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer (1-99999):");
        int number = input.nextInt();
        int primeSum = 0;
        for (int i=1;i<=number;i++) {
            boolean x = false;
            for (int j=2;j<i;j++) {
                if (i%j==0) {
                        x = true;
                }
            }
            if (i == 1) {
                x = true;
            }
            if (x == false) {
                primeSum += i;
            }
        }
        // primeSum is an int variable
        System.out.println(primeSum);    
    }
    
}
