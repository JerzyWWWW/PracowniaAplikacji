import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
    }
    // Zadanie   1
    public static void zadanie1() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("[Zadanie 1] Podaj dodatnią liczbę calkowita: ");
        int n = scanner.nextInt();
        System.out.print("Wynik: ");
        for (int i = 1; i <= n; i += 2) {
            System.out.print(i + (i + 2 <= n ? ", " : ""));
        }
        System.out.println();
    }
    // Zadanie  2
    public static void zadanie2() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("[Zadanie 2] Podaj liczbę całkowitą dodatnią n: ");
        int n = scanner.nextInt();
        int power = 1;
        while (power <= n) {
            System.out.println(power);
            power *= 2;
        }
    }
    // Zadanie   3
    public static void zadanie3() {
        Scanner scanner = new Scanner(System.in);
        int suma = 0;
        int liczba;
        System.out.println("[Zadanie 3] Wprowadzaj liczby (0 kończy):");
        do {
            liczba = scanner.nextInt();
            suma += liczba;
        } while (liczba != 0);
        System.out.println("Suma wszystkich podanych liczb: " + suma);
    }
    // Zadanie  4
    public static void zadanie4() {
        Scanner scanner = new Scanner(System.in);
        int liczba;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        boolean czyPodano = false;
        System.out.println("[Zadanie 4] Wprowadzaj liczby całkowite (0 kończy):");
        while (true) {
            liczba = scanner.nextInt();
            if (liczba == 0) break;

            if (!czyPodano) {
                min = liczba;
                max = liczba;
                czyPodano = true;
            } else {
                if (liczba < min) min = liczba;
                if (liczba > max) max = liczba;
            }
        }
        if (czyPodano) {
            int sumaMinMax = min + max;
            double srednia = (double) sumaMinMax / 2.0;
            System.out.println("Najmniejsza: " + min);
            System.out.println("Największa: " + max);
            System.out.println("Suma największej i najmniejszej: " + sumaMinMax);
            System.out.println("Średnia arytmetyczna: " + srednia);
        } else {
            System.out.println("Nie podano żadnych liczb.");
        }
    }
    // Zadanie   5
    public static void zadanie5() {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int wylosowana = rand.nextInt(100) + 1;
        int strzal;
        System.out.println("[Zadanie 5] Komputer wylosował liczbę od 1 do 100. odgadnij ją");
        do {
            System.out.print("Podaj swoją propozycję: ");
            strzal = scanner.nextInt();
            if (strzal > wylosowana) {
                System.out.println("Podałeś za dużą wartość");
            } else if (strzal < wylosowana) {
                System.out.println("Podałeś za małą wartość");
            } else {
                System.out.println("Gratulacje!");
            }
        } while (strzal != wylosowana);
    }
    // Zadanie    6
    public static void zadanie6() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("[Zadanie 6] rysowanie prostokata");
        System.out.print("Podaj znak wypełnienia (np. x): ");
        char zn = scanner.next().charAt(0);
        System.out.print("Podaj x (kolumna lewego górnego rogu): ");
        int x = scanner.nextInt();
        System.out.print("Podaj y (wiersz lewego górnego rogu): ");
        int y = scanner.nextInt();
        System.out.print("Podaj szerokość a: ");
        int a = scanner.nextInt();
        System.out.print("Podaj wysokość b: ");
        int b = scanner.nextInt();

        // Odstęp w pionie
        for (int i = 1; i < y; i++) {
            System.out.println();
        }

        // Rysowanie prostokąta
        for (int i = 0; i < b; i++) {
            for (int j = 1; j < x; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < a; j++) {
                System.out.print(zn);
            }System.out.println();
        }
    }
    // Zadanie    7
    public static void zadanie7() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("[Zadanie 7] Podaj wysokość choinki n (> 0): ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }// Zadanie   8



    public static void zadanie8() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("[Zadanie 8] Podaj liczbę do obliczenia silni: ");
        int n = scanner.nextInt();
        long silnia = 1;

        for (int i = 1; i <= n; i++) {
            silnia *= i;
        }
        System.out.println("Silnia z " + n + " wynosi: " + silnia);
    }

    // Zadanie   9
    public static void zadanie9() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("[Zadanie 9] Podaj  slowo do sprawdzenia: ");
        String slowo = scanner.next();
        boolean czyPalindrom = true;
        int len = slowo.length();

        for (int i = 0; i < len / 2; i++) {
            if (slowo.charAt(i) != slowo.charAt(len - 1 - i)) {
                czyPalindrom = false;
                break;
            }
        }

        if (czyPalindrom) {
            System.out.println("Słowo \"" + slowo + "\" jest palindromem.");
        } else {
            System.out.println("Słowo \"" + slowo + "\" NIE jest palindromem.");
        }
    }

    // Zadanie  10
    public static void zadanie10() {
        System.out.println("[Zadanie 10] Dwie pętle:");
        zewnetrzna:
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                continue;
            }
            System.out.println("Głowna petla  (i) = " + i);

            for (int j = 1; j <= 10; j++) {
                System.out.println("  Zagniezdzona  (j) = " + j);if (j > i) {
                    continue zewnetrzna;}
            }
         }
    }
}