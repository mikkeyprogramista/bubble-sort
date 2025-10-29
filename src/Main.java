public class Main {
    public static void main(String[] args) {
        int max = 1000;
        int min = 0;
        int[] array = new int[100];

        for (int i = 0; i < array.length; i++) {
            array[i] = (int) Math.floor((Math.random() * (max - min + 1)) + min);
        }

        bubbleSort(array);
    }

    /* **************************************************
        nazwa:               bubbleSort()
        opis:                Metoda wykonuje sortowanie bąbelkowe na dostarczonej tablicy
        parametry:           int[] array
        zwracany typ:        brak
        autor:               0123456789
       ************************************************** */
    public static void bubbleSort(int[] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - 1; j++) {
               if (array[j] > array[j + 1]) {
                   int temp = array[j];
                   array[j] = array[j + 1];
                   array[j + 1] = temp;
               }
            }
        }

        System.out.println("Posortowane elementy: ");
        for (int element : array) {
            System.out.print(element + ", ");
        }
    }
}
