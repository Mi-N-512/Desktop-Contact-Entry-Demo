/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package entryproj;

import javax.swing.*;

/**
 *
 * @author Contributor
 */
public class UseEntry {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Enter a name");
        String cell = JOptionPane.showInputDialog("Enter a phone number");
        String email = JOptionPane.showInputDialog("Enter a phone email");
   // Entry entry = new Entry(name , cell);
    EmailEntry entry = new EmailEntry (name,cell,email);
        System.out.println(entry.toString());
    
    
    }
}
