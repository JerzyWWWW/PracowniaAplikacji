
public class Main {
    public static void main(String[] args) {

    System.out.println("Pętla 1");
    for (int i = 0; i < 10; i++) { // i = i + 1
        System.out.println("Iterator: " + i);
    }

            System.out.println("\nPętla 2");
    for (int i = 0; i < 10; i = i + 2) { // i += 2
        System.out.println("Iterator: " + i);
    }

            System.out.println("\nPętla 3");
    for (int i = 10; i > 0; i--) { // i = i - 1
        System.out.println("Iterator: " + i);
    }

            System.out.println("\nPętla 4");
    for (int i = 0; i < 5; i++) {
        System.out.println("\nIterator i: " + i);
        for (int j = 0; j < 3; j++) {
        System.out.print("Iterator j: " + j + ", ");
        }
                }

int[] tablica = {1, 2, 3, 4, 5};

    System.out.println("\n\nPętla 5");
    for (int element: tablica) {
        System.out.println("Element tablicy: " + element);
    }

            System.out.println("\nPętla 6");

int i = 0;
    while (i < 5) {
        System.out.println("Iterator: " + i);
i++;
        }

        System.out.println("\nPętla 7");
int j = 0;
    do {
            System.out.println("Iterator: " + j);
j++;
           } while(j < 5);}
}