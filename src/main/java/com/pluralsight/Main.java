package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.security.spec.ECField;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scan = new Scanner(System.in);
        String file1 = "goldilocks.txt";
        String file2 = "hansel_and_gretel.txt";
        String file3 = "mary_had_a_little_lamb.txt";

        boolean isRunning = true;
        int menuChoice = -1;

        while (isRunning) {
            System.out.println("Welcome to Bedtime Stories");
            System.out.println("1. Goldilocks");
            System.out.println("2. Hansel And Gretel");
            System.out.println("3. Mary Had A Little Lamb");
            System.out.println("4. Exit");
            System.out.print("Please choose which story to read (1-4): ");

            try {
                menuChoice = scan.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.\n");
                scan.nextLine();
                continue;
            }

            switch (menuChoice) {
                case 1:
                    readFile(file1);
                    break;
                case 2:
                    readFile(file2);
                    break;
                case 3:
                    readFile(file3);
                    break;
                case 4:
                    System.out.println("Have a great day!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("No menu option with that input.");
            }

            System.out.println();
        }

        scan.close();
    }

    private static void readFile(String file) throws IOException {
        BufferedReader br = null;
        try{
            br= new BufferedReader(new FileReader(file));
            String line;
            int count=1;
            while ((line = br.readLine()) != null) {
                //just to clear out empty lines.
//                if(line.trim().isEmpty()){
//                    continue;
//                }
                System.out.println(count +". " + line);
                count++;
            }
            System.out.println("\n The End!");
        } catch (Exception e) {
            System.out.println("File could not be read, we apologize!");
        }
        if (br != null) {
            try {
                br.close();
            } catch (Exception e) {
                System.out.println("Error closing file.");
            }
        }
    }
}
