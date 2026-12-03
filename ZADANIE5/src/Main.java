import java.util.Arrays;

        // Zadanie 1
            public static int podajWiek() {
                return 25;
        }

        // zadanie 2
            public static String podajImie() {
            return "Jan";
        }

        // zadanie 3
         public static void obliczPodstawoweDzialania(double a, double b) {
            System.out.print("Suma: " + (a + b) + ", Różnica: " + (a - b) + ", Iloczyn: " + (a * b) + "\n");
        }

        // zadanie 4
            public static boolean czyParzysta(int liczba) {
            return liczba % 2 == 0;
        }

        // Zadanie 5
            public static boolean czyPodzielnaPrzez3I5(int liczba) {
            return (liczba % 3 == 0) && (liczba % 5 == 0);
        }

        // Zadanie 6
            public static double doTrzeciejPotegi(double liczba) {
            return Math.pow(liczba, 3);
        }

        // Zadanie 7
            public static double pierwiastekKwadratowy(double liczba) {
            return Math.sqrt(liczba);
        }

        // zadanie 8
        public static boolean czyTrojkatProstokatny(double a, double b, double c) {
            if (a <= 0 || b <= 0 || c <= 0) {
                return false;
            }
            double[] boki = { a, b, c };
            Arrays.sort(boki);

            double lewaStrona = Math.pow(boki[0], 2) + Math.pow(boki[1], 2);
            double prawaStrona = Math.pow(boki[2], 2);
            return Math.abs(lewaStrona - prawaStrona) < 0.0001;
        }

        // Zadanie 9
        public static char ostatniZnak(String tekst) {
            return tekst.charAt(tekst.length() - 1);
        }

        // Zadanie 10
            public static boolean czyPalindrom(String tekst) {
            String wyczyszczony = tekst.toLowerCase();
            int lewy = 0;
            int prawy = wyczyszczony.length() - 1;

            while (lewy < prawy) {
                if (wyczyszczony.charAt(lewy) != wyczyszczony.charAt(prawy)) {
                    return false;
                }
                lewy++;
                prawy--;
            }
            return true;
        }

        // zadanie 11
         public static int sumaTablicy(int[] tablica) {
            int suma = 0;
            for (int element : tablica) {
                suma += element;
            }
            return suma;
        }

        // zadanie 12
        public static int zliczWystapienia(String tekst, char szukanyZnak) {
            int licznik = 0;
            for (int i = 0; i < tekst.length(); i++) {
                if (tekst.charAt(i) == szukanyZnak) {
                    licznik++;
                }
            }
            return licznik;
        }