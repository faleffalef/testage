package org.example;

import java.util.Scanner;

public class Main {
    public static String agee(int age) {
        if (age < 18) {
            return "ребенок";
        } else if (age >= 18 && age < 60) {
            return "взрослый";
        } else {
            return "пенсионер";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("ваш возраст: ");
        int userAge = scanner.nextInt();

        String category = agee(userAge);
        System.out.println(category);
    }
}