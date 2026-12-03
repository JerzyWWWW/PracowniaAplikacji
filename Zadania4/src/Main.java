void main() {

    int[] tab1 = {10, 20, 30, 40};
    int[] tab2 = {1, 2, 3, 4, 5};

    for (int i = 0; i < 4; i += 2) {
        System.out.println(tab1[i]);
    }
    for (int i = 0; i < 5; i += 2) {
        System.out.println(tab2[i]);
    }

    int[] liczby = {15, 8, 42, 23, 4, 16};

    int max = liczby[0];

    for (int i = 1; i < liczby.length; i++) {
        if (liczby[i] > max) {
            max = liczby[i];
        }
    }

    System.out.println("Największa liczba to: " + max);
}






}