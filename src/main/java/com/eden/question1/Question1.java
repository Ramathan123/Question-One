package com.eden.question1;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Question1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Customer> customers = new ArrayList<>();
        int numberOfCustomers = 6;

        System.out.println("NWSC Monthly Water Billing System ");

        while (customers.size() < numberOfCustomers) {
            int currentCustomer = customers.size() + 1;
            System.out.print("Enter monthly water consumption (m3) for customer " + currentCustomer + ": ");
            
            try {
                double consumption = scanner.nextDouble();
                if (consumption < 0) {
                    System.out.println("Error: Consumption cannot be negative. Please try again.\n");
                    continue;
                }
                
                Customer customer = new Customer(consumption);
                customers.add(customer);
                
                // Output individual customer details
                System.out.printf("Consumption: %.2f m3\n", customer.getConsumption());
                System.out.println("Customer Band: " + customer.getBand());
                System.out.printf("Total Monthly Bill: %,.2f UGX\n\n", customer.getTotalBill());
                
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input. Please enter a valid numerical value.\n");
                scanner.next(); // Clear the invalid input from the scanner buffer
            }
        }

        // Generate Billing Summary
        System.out.println(" Billing Summary");
        
        int lifelineCount = 0;
        int domesticLowCount = 0;
        int domesticHighCount = 0;
        int commercialCount = 0;
        int industrialCount = 0;
        int institutionalCount = 0;
        
        double totalRevenue = 0;

        for (Customer customer : customers) {
            totalRevenue += customer.getTotalBill();
            
            switch (customer.getBand()) {
                case "LIFELINE":
                    lifelineCount++;
                    break;
                case "DOMESTIC LOW":
                    domesticLowCount++;
                    break;
                case "DOMESTIC HIGH":
                    domesticHighCount++;
                    break;
                case "COMMERCIAL":
                    commercialCount++;
                    break;
                case "INDUSTRIAL":
                    industrialCount++;
                    break;
                case "INSTITUTIONAL":
                    institutionalCount++;
                    break;
            }
        }

        double averageBill = totalRevenue / numberOfCustomers;

        System.out.println("Customers per Band:");
        System.out.println("LIFELINE: " + lifelineCount);
        System.out.println("DOMESTIC LOW: " + domesticLowCount);
        System.out.println("DOMESTIC HIGH: " + domesticHighCount);
        System.out.println("COMMERCIAL: " + commercialCount);
        System.out.println("INDUSTRIAL: " + industrialCount);
        System.out.println("INSTITUTIONAL: " + institutionalCount);
        
        System.out.printf("\nTotal Monthly Revenue Collected: %,.2f UGX\n", totalRevenue);
        System.out.printf("Average Bill per Customer: %,.2f UGX\n", averageBill);

        scanner.close();
    }
}
