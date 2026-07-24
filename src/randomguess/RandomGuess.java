/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package randomguess;

/**
 *
 * @author 26013645
 */
import javax.swing.JOptionPane;
public class RandomGuess {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
 JOptionPane.showMessageDialog(null,"Thimk of a number between 1 and 10.");
       
 int randomNumber = 1 + (int)(Math.random() * 10);
 
 JOptionPane.showMessageDialog(null,"The number is " + randomNumber);
    }
    
}
