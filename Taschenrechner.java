import java.util.Scanner;

public class Taschenrechner {

    public double summeBerechnen(Scanner sc) {
        double summe = 0;
        System.out.println("\n(Zahlen eingeben. Zum Beenden '0' eingeben)");
        while (true) {
            try {
                System.out.print("Zahl: ");
                String input = sc.next().replace(",", ".");
                double zahl = Double.parseDouble(input);
                if (zahl == 0) break;
                summe += zahl;
            } catch (Exception e) {
                System.out.println("Fehler: Nur Zahlen!");
            }
        }
        return summe;
    }

    public double differenzBerechnen(Scanner sc) {
        double ergebnis = 0;
        try {
            System.out.print("Startwert: ");
            ergebnis = Double.parseDouble(sc.next().replace(",", "."));
            System.out.println("(Abzuziehende Zahlen. '0' zum Beenden)");
            while (true) {
                System.out.print("Zahl: ");
                String input = sc.next().replace(",", ".");
                double zahl = Double.parseDouble(input);
                if (zahl == 0) break;
                ergebnis -= zahl;
            }
        } catch (Exception e) {
            System.out.println("Fehler!");
        }
        return ergebnis;
    }

    public double produktBerechnen(int anzahl, Scanner sc) {
        double ergebnis = 1;
        for (int i = 1; i <= anzahl; i++) {
            while (true) {
                try {
                    System.out.print(i + ". Zahl: ");
                    ergebnis *= Double.parseDouble(sc.next().replace(",", "."));
                    break;
                } catch (Exception e) {
                    System.out.println("Fehler!");
                }
            }
        }
        return ergebnis;
    }

    public double wurzelBerechnen(Scanner sc) {
        try {
            System.out.print("Zahl für Wurzel: ");
            double zahl = Double.parseDouble(sc.next().replace(",", "."));
            if (zahl < 0) {
                System.out.println("Fehler: Negativ!");
                return 0;
            }
            return Math.sqrt(zahl);
        } catch (Exception e) {
            return 0;
        }
    }

    public double potenzBerechnen(Scanner sc) {
        try {
            System.out.print("Basis: ");
            double basis = Double.parseDouble(sc.next().replace(",", "."));
            System.out.print("Exponent: ");
            double exponent = Double.parseDouble(sc.next().replace(",", "."));
            return Math.pow(basis, exponent);
        } catch (Exception e) {
            return 0;
        }
    }
}