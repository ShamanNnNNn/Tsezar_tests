package org.example;

import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static <mvn> void main(String[] args) throws IOException {
        Shifr shifr = new Shifr();

        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        int number = scanner.nextInt();
        scanner.close();
        shifr.moving(text, number);
        //shifr.re_moving(text, number);
    }
}