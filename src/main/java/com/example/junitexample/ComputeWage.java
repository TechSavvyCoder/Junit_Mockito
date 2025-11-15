package com.example.junitexample;

import java.util.Scanner;

public class ComputeWage {

    private String name;
    private double gTotal;
    private int hours;
    private String empType;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getgTotal() {
        return gTotal;
    }

    public void setgTotal(double gTotal) {
        this.gTotal = gTotal;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public String getEmpType() {
        return empType;
    }

    public void setEmpType(String empType) {
        this.empType = empType;
    }

    public void acceptData() {
        boolean inputValid = false;
        Scanner key = new Scanner(System.in);

        System.out.print("Enter your name: ");
        name = key.nextLine();

        System.out.print("Enter the Employee Type: ");
        empType = key.nextLine();

        while (!inputValid) {
            System.out.print("Enter the hours: ");
            String inputHours = key.next();

            try {
                hours = Integer.parseInt(inputHours);
                inputValid = true;
            }  catch (NumberFormatException e) {
                System.out.print("You didn't enter a valid number");
            }
        }
    }

    public double computeWage() {
        if(hours > 40) {
            gTotal = (40 * 15) + (16.5 * (hours - 40));
        } else {
            gTotal = hours * 15;
        }

        return gTotal;
    }

    public void displayWage() {
        System.out.println("The total Wage of " + name + " is " + gTotal);
    }

    public void addBonus(Bonus_Interface b) {
        double totalWage = gTotal + b.Bonus(empType);
        setgTotal(totalWage);

        System.out.println("The total Wage with bonus is " + totalWage);
    }

}
