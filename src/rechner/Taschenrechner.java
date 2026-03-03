package rechner;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class Taschenrechner {


public static void main(String[] args) {
    TaschenrechnerHilfe.einzelneBerechnung();
    System.out.print("\nFür eine weitere Berechnung \"j\" eingeben, zum Beenden ein beliebiges anderes Zeichen. ");
    Scanner sc2 = new Scanner(System.in);
    String cont = sc2.next();
    while(Objects.equals(cont, "j")) {
        TaschenrechnerHilfe.einzelneBerechnung();
        System.out.print("\nFür eine weitere Berechnung \"j\" eingeben, zum Beenden ein beliebiges anderes Zeichen. ");
        sc2 = new Scanner(System.in);
        cont = sc2.next();
    }
}
}
