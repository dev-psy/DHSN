package rechner;

import java.util.ArrayList;
import java.util.Scanner;

public class Taschenrechner {
    static final double pi = 3.14159;
    static String[] operatoren = {"+", "-", "*", "/"};
    static boolean match = false;

    static void main(String[] args) {
        System.out.println("Bitte gib zwei Zahlen und eine Rechenoperation ein: ");
        Scanner sc = new Scanner(System.in);
        System.out.print("Erste Zahl: ");
        double x = sc.nextDouble();
        System.out.print("Zweite Zahl: ");
        double y = sc.nextDouble();
        System.out.print("Operator: ");
        String op = sc.next();
        System.out.println("Die Rechenoperation ist: " + x + " " + op + " " + y);
        for(int i = 0; i < operatoren.length; i++) {
            if(op.equals(operatoren[i])) {
                System.out.println(berechnen(x, y, i));
                match = true;
            }
        }
        if(!match) {
            System.out.println(vergleichen(x, y));
        }


/*
        System.out.println(berechnen());
        System.out.println(vergleichen());

        System.out.println("x als Integer = " + asInt(x));
        System.out.println("y als Integer = " + asInt(y)); */
    }

    static double berechnen(double zahl1, double zahl2, int operator) {
        double result = 0;
        switch (operator){
            case 0:
                result = zahl1 + zahl2;
                break;
            case 1:
                result = zahl1 - zahl2;
                break;
            case 2:
                result = zahl1 * zahl2;
                break;
            case 3:
                result = zahl1 / zahl2;
                break;
        };
        return result;
    }

    static String vergleichen(double zahl1, double zahl2) {
        String vergleich="";
        if (zahl1 < zahl2){
            vergleich = zahl1 + " ist kleiner als " + zahl2;
        }  else if (zahl1 > zahl2){
            vergleich = zahl2 + " ist größer als " + zahl1;
        } else vergleich = zahl1 + " ist gleich groß wie " + zahl2;
        return vergleich;
    }

    static int asInt(double n){
        int nAsInt = (int)n;
        return nAsInt;
    }

}
