package com.froyojo;

import java.util.Scanner;

public class Main {

    public static int add(int num1, int num2) {
        return num1 + num2;
    }

    public static int subtract(int num1, int num2) {
        return num1 - num2;
    }

    public static int multiply(int num1, int num2) {
        return num1 * num2;
    }

    public static int divide(int num1, int num2) {
        return num1 / num2;
    }

    public static void printResult(int result) {
        String messagePrint = "The result is: " + result;
        System.out.println(messagePrint);
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your math of choice: add, sub, mult, div");
        String selection = scanner.nextLine();

        System.out.println("Enter the first number:");
        int firstNum = scanner.nextInt();

        System.out.println("Enter the second number:");
        int secondNum = scanner.nextInt();

        int result;

        switch (selection) {
            case "add":
                result = add(firstNum, secondNum);
                break;
            case "sub":
                result = subtract(firstNum, secondNum);
                break;
            case "mult":
                result = multiply(firstNum, secondNum);
                break;
            case "div":
                result = divide(firstNum, secondNum);
                break;
            default:
                return;
        }

        printResult(result);
    }
}
