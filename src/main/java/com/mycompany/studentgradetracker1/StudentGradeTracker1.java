/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentgradetracker1;

import javax.swing.JOptionPane;

/**
 *
 * @author Regine Grace  Butlay
 */
public class StudentGradeTracker1 {
 public static void main(String[] args) {
      
      

        int choice = 0;

            do {
                String menu = "STUDENT GRADE TRACKER\n\n"
                            + "1 - Add Student\n"
                            + "2 - Display All Students\n"
                            + "3 - Search Student\n"
                            + "4 - Exit\n\n"
                            + "Enter choice: ";
                choice = Integer.parseInt(JOptionPane.showInputDialog(menu));

                switch (choice) {
                    case 1:
                       
                        String name = JOptionPane.showInputDialog("Enter student name:");
                        break;

                    case 2:
                        

                            JOptionPane.showMessageDialog(null, "No students yet.");
                        break;

                    case 3:
                       
                        String search = JOptionPane.showInputDialog("Enter name to search:");
                                break;
                            
                      
                    case 4:
                    
                        JOptionPane.showMessageDialog(null, "Goodbye!");
                        
                        break;

                    default:
                        JOptionPane.showMessageDialog(null, "Invalid choice!");
                        break;
                }   

            } while (choice != 4);
    }
}
                
            
        
       
        
    

