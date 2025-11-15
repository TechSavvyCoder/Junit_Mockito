package com.example.junitexample;

public class Bonus_Implement implements Bonus_Interface {
    @Override
    public double Bonus(String eetype) {
        if(eetype.equals("regular")) {
            return 2000.0;
        } else {
            return 1000.0;
        }
    }
}
