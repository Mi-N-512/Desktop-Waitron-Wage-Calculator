/*Contributor 22/1/21 exam momento
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package wages;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Wages {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        String name ="";
        String normhoursstr = "";
        double normhours = 0.0;
        String othoursstr = "";
        double othours = 0.0;
        double daywage = 0.0;
        double weekwage =0.0;
        int counter = 0;
        double  totwage =0.0;
        
          String normhoursstrw = "";
        double normhoursw = 0.0;
        String othoursstrw = "";
        double othoursw = 0.0;
        double daywagew = 0.0;
        double weekwwage =0.0;
        int inom = 0;
        String maxname = "";
        double maxtotwage = 0.0;
        
        
        for (int ino = 0; ino <= 5; ino=ino+1)
        {
            
        
        name = JOptionPane.showInputDialog("Enter the waitron's name?");
        totwage = 0.0;
        weekwage = 0.0;
        weekwwage = 0.0;
        for (counter = 1; counter <=5; counter=counter+1) {
            
        
        normhoursstr = JOptionPane.showInputDialog("Enter normal weekday hours worked");
        normhours = Double.parseDouble (normhoursstr);
        othoursstr = JOptionPane.showInputDialog("Enter the over time week hours worked");
       othours = Double.parseDouble (othoursstr);
        daywage = normhours * 8 + othours *12;
        weekwage = weekwage + daywage;
        }
        
        
         for (counter = 1; counter <=2; counter=counter+1) {
            
            normhoursstrw = JOptionPane.showInputDialog("Enter normal weekend hours worked");
        normhoursw = Double.parseDouble (normhoursstrw);
        othoursstrw = JOptionPane.showInputDialog("Enter the over time weekend hours worked");
       othoursw = Double.parseDouble (othoursstrw);
        daywagew = normhoursw * 10 + othoursw *12;
        weekwwage = weekwwage + daywagew;
        }
        
        totwage = weekwage + weekwwage;
        System.out.println(name + " total wage: " + totwage);
            if (totwage > maxtotwage) {
                maxname = name;
                maxtotwage = totwage;
            }else{
                
            }
            
            
            
            }
        System.out.println("The person that is earning the most is " + maxname);
        
        
    }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    

