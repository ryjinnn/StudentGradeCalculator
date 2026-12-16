package com.mycompany.studentgradetracker1;
import javax.swing.JOptionPane;

public class StudentGradeTracker1 {
 public static void main(String[] args) {

        String[] names = new String [100];
        int[][] grades = new int[100][3];
        double[] average = new double[100];
        String[] remarks = new String[100];
        int count = 0;
        int choice = 0;
        int grade = 0;
        boolean valid = false;

            do {
                String menu = "STUDENT GRADE TRACKER\n\n"
                            + "1 - Add Student\n"
                            + "2 - Display All Students\n"
                            + "3 - Search Student\n"
                            + "4 - Exit\n\n"
                            + "Enter choice: ";
                 String choiceInput = JOptionPane.showInputDialog(menu);
                   if (choiceInput == null) {
                       choice = 4;
                   } else {
                       try {
                           choice = Integer.parseInt(choiceInput);
                       } catch (NumberFormatException e) {
                           JOptionPane.showMessageDialog(null, "Invalid! Please enter a number only.");
                           choice = 0;
                           continue;
                       }
                   }

                switch (choice) {
                    case 1:
                       String name = JOptionPane.showInputDialog("Enter student name:");
                          if (name == null || name.trim().isEmpty()) {
                            JOptionPane.showMessageDialog(null, "Name cannot be empty!");
                            break;
                          }
                          names[count] = name;

                             for(int i=0;i<3;i++){
                                  boolean valid = false;
                                  while (valid == false) {
                                      String gradeInput = JOptionPane.showInputDialog("Enter grade " + (i + 1) + " (0-100):");
                                      if (gradeInput == null) {
                                          break;
                                      }
                                      try {
                                          grade = Integer.parseInt(gradeInput);
                                          if (grade < 0 || grade > 100) {
                                              JOptionPane.showMessageDialog(null, "Invalid! Grade must be 0 to 100 only.");
                                          } else {
                                              valid = true;
                                          }
                                      } catch (NumberFormatException e) {
                                          JOptionPane.showMessageDialog(null, "Invalid! Please enter a number only, not letters.");
                                      }
                                  }
                                 grades[count][i] = grade;
                            }

                           average [count] = (grades[count][0] + grades[count][1] + grades[count][2]) / 3.0;

                              if (average[count] >=75)  {
                                  remarks[count] = "PASSED";
                              }else{
                                  remarks[count] = "FAILED";
                              }
                               count++;
                               JOptionPane.showMessageDialog(null, "Student added!");
                              break;

                    case 2:
                        if (count == 0){
                            JOptionPane.showMessageDialog(null,"No students yet. ");
                        }else{
                            String output = "---STUDENT LIST---\n\n";
                            for (int i = 0; i < count; i++){
                                 output += "Name: " + names[i] + "\n";
                                 output += "Grades: " + grades[i][0] + ", " + grades[i][1] + ", " + grades[i][2] + "\n";
                                 output += "Average: " + String.format("%.2f", average[i]) + "\n";
                                 output += "Remarks: " + remarks[i] + "\n";
                                 output += "--------------------\n";
                            }
                                JOptionPane.showMessageDialog(null, output);
                            } break;

                     case 3:
                        
                        String search = JOptionPane.showInputDialog("Enter name to search:");
                         if (search == null) {
                              break;
                         }
                         boolean found = false;
                         for (int i = 0; i < count; i++) {
                            if (names[i].equalsIgnoreCase(search)) {
                                String output = "FOUND!\n\n";
                                output += "Name: " + names[i] + "\n";
                                output += "Grades: " + grades[i][0] + ", " + grades[i][1] + ", " + grades[i][2] + "\n";
                                output += "Average: " + String.format("%.2f", average[i]) + "\n";
                                output += "Remarks: " + remarks[i];
                                JOptionPane.showMessageDialog(null, output);
                                found = true;
                                break;
                            }
                        }

                        if (found == false) {
                            JOptionPane.showMessageDialog(null, "Student not found.");
                        }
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
                
            
        
       
        
    

