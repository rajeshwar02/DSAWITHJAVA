package Methods;

import java.util.Scanner;

public class Calculator {
    public int add(int a , int b){
        return a + b;

    }
    public static void main(String[]args){
        int a = 20;
        int b = 10;

        Calculator obj = new Calculator();
        System.out.println("Sum = " + obj.add(a , b));

    }
}
