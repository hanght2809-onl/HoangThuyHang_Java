package com.baithijava;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

        int n;

        while (true) {
            try {
                System.out.print("Enter number of computers: ");
                n = Integer.parseInt(sc.nextLine().trim());

                if (n > 0) {
                    break;
                }

                System.out.println("Number must be greater than 0!");

            } catch (NumberFormatException e) {
                System.out.println("Please enter an integer!");
            }
        }

        Computer[] computers = new Computer[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter computer " + (i + 1));

            while (true) {
                try {
                    Computer c = new Computer();

                    System.out.print("Enter ID: ");
                    c.setId(Integer.parseInt(sc.nextLine().trim()));

                    System.out.print("Enter manufacturer: ");
                    c.setManufacturer(sc.nextLine());

                    System.out.print("Enter year: ");
                    c.setYear(Integer.parseInt(sc.nextLine().trim()));

                    System.out.print("Enter price: ");
                    c.setPrice(Double.parseDouble(sc.nextLine().trim()));

                    computers[i] = c;
                    break;

                } catch (NumberFormatException e) {
                    System.out.println("Invalid number! Please try again.");

                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    System.out.println("Please enter again!");
                }
            }
        }

        System.out.println("\n===== COMPUTER LIST =====");

        for (int i = 0; i < n; i++) {
            System.out.println("\nComputer " + (i + 1));
            computers[i].displayInfo();
        }

        }
    }
}