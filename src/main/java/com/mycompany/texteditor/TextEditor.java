/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.texteditor;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class TextEditor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdvancedEditor editor = new AdvancedEditor(10); // max 10 lines

        int choice;
        do {
            System.out.println("=== Simple Text Editor ===");
            System.out.println("1. Add Line");
            System.out.println("2. View Text");
            System.out.println("3. Delete Line");
            System.out.println("4. Search Word");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter text: ");
                    String text = sc.nextLine();
                    editor.addLine(text);
                    break;
                case 2:
                    editor.viewText();
                    break;
                case 3:
                    System.out.print("Enter line number to delete: ");
                    int lineNum = sc.nextInt();
                    editor.deleteLine(lineNum);
                    break;
                case 4:
                    System.out.print("Enter word to search: ");
                    String word = sc.nextLine();
                    editor.searchWord(word);
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);
    
    }
}
