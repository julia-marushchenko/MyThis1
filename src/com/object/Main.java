/**
 * Java program to use this for creating class instance.
 */

package com.object;

/**
 * Main class.
 */
public class Main {

    // Numeric fields
    int number = 10;
    int number1 = 20;


    // Method display to print fields of Main class
    void display(Main m){
        System.out.println("First Field = " + m.number + ", Second Field = " + m.number1);
    }


    // Method get calls method display and gives it new instance of a class
    void get() {
        display(this);
    }


    // Main method to run java program.
    public static void main(String[] args) {

        // Calling method get()
        new Main().get();

    }
}