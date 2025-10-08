import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.IntStream;

public class NeueArrayUebung {
    public static void main(String args[]) {
        Scanner tastatur = new Scanner(System.in);
        //Einfach (1–7)

        //1.Array erstellen
        // Deklariere ein Array mit den Zahlen 1, 2, 3, 4, 5 und gib alle
        // Elemente in der Konsole aus.

        int[] erstesArray = {1, 2, 3, 4, 5};
        System.out.println("Das erste Array: ");
        for (int i = 0; i < erstesArray.length; i++) {
            System.out.printf("Index %d = %d\n", i, erstesArray[i]);
        }

        //2.Zugriff auf Elemente
        // Gib das erste, mittlere und letzte
        // Element eines Arrays aus: {10, 20, 30, 40, 50}.

        int[] zweitesArray = {10, 20, 30, 40, 50};
        System.out.println("\nDas zweite Array: ");
        System.out.printf("Das erste Element = %d\n", zweitesArray[0]);
        System.out.printf("Das mittlere Element = %d\n", zweitesArray[2]);
        System.out.printf("Das letzte Element = %d\n\n", zweitesArray[4]);

        //3.Summe berechnen
        // Berechne die Summe aller Elemente im Array {3, 5, 7, 2, 8}.

        int[] drittesArray = {3, 5, 7, 2, 8};
        int sum = 0;
        for (int i = 0; i < drittesArray.length; i++) {
            sum += drittesArray[i];
        }
        System.out.printf("\nDie Summe aller Elemente in drittem Array ist: %d.\n", sum);

        //4.Größtes Element finden
        // Finde das größte Element im Array {12, 45, 2, 67, 34, 89, 5}.

        int[] viertesArray = {12, 45, 2, 67, 34, 89, 5};
        int max = viertesArray[0];
        for (int i = 0; i < viertesArray.length; i++) {
            if (viertesArray[i] > max)
                max = viertesArray[i];
        }
        System.out.printf("\nDas großte Element im vierten Array ist: %d.\n", max);

        //5.Kleinstes Element finden
        // Finde das kleinste Element im Array {23, 11, 45, 2, 99}.

        int[] fuenftesArray = {23, 11, 45, 2, 99};
        int min = fuenftesArray[0];
        for (int i = 0; i < fuenftesArray.length; i++) {
            if (fuenftesArray[i] < min)
                min = fuenftesArray[i];
        }
        System.out.printf("\nDas kleinste Element im vierten Array ist: %d.\n", min);


        //6.Durchschnitt berechnen
        // Berechne den Durchschnitt aller Zahlen im Array {5, 10, 15, 20, 25}.

        int[] sechstesArray = {5, 10, 15, 20, 25};
        int durchschnitt = 0;
        int summe = 0;
        int elementanzahl = sechstesArray.length;
        for (int i = 0; i < sechstesArray.length; i++) {
            summe += sechstesArray[i];
        }
        durchschnitt = summe / elementanzahl;
        System.out.printf("\nDer Durschnitt aller Zahlen im sechten Array beiträgt: %d\n", durchschnitt);

        //7.Elemente zählen
        // Zähle, wie viele gerade Zahlen in einem Array vorkommen: {2, 7, 8, 3, 6, 10}.
        int[] siebtesArray = {2, 7, 8, 3, 6, 10};
        int geradeAnzahl = 0;
        for (int i = 0; i < siebtesArray.length; i++) {
            if (siebtesArray[i] % 2 == 0)
                geradeAnzahl++;
        }
        System.out.printf("Die Anzahl gerader Zahlen im siebten Array ist %d.\n\n", geradeAnzahl);
        //Mittel (8–14)

        //8.Werte verdoppeln
        // Erstelle ein neues Array, in dem jedes Element
        // des Original-Arrays verdoppelt ist.

        int[] verdoppeltesArray = new int[6];
        System.out.println("Das verdoppelte Array is: ");
        for (int i = 0; i < siebtesArray.length; i++) {
            verdoppeltesArray[i] = siebtesArray[i] * 2;
            System.out.printf("%d\n", verdoppeltesArray[i]);
        }

        //9.Array umdrehen
        // Gib die Elemente eines Arrays in umgekehrter Reihenfolge aus.

        int[] orReverseArray = {1, 2, 3, 4, 5};
        for (int i = 0; i < orReverseArray.length / 2; i++) {
            int temp = orReverseArray[i];
            orReverseArray[i] = orReverseArray[orReverseArray.length - 1 - i];
            orReverseArray[orReverseArray.length - 1 - i] = temp;
            }
        System.out.println("\nDas umgekehrte Array is: " + Arrays.toString(orReverseArray));

        //10.Zwei Arrays addieren
        // Addiere zwei Arrays gleicher Länge elementweise:
        // Beispiel: {1,2,3} + {4,5,6} → {5,7,9}

       int[] arr1 = {1, 2, 3, 4, 5};
       int[] arr2 = {6, 7, 8, 9, 10};
       int[] sumResultArr = new int[arr1.length];
       for (int i = 0; i < arr1.length; i++) {
           sumResultArr[i] = arr1[i] + arr2[i];
       }
       System.out.println("\nSum Array: " + Arrays.toString(sumResultArr));

        //11.Array sortieren
        // (Bubble Sort oder Arrays.sort)
        // Sortiere ein Array in aufsteigender Reihenfolge.

        int[] dirOrderArr = {7, -2, 31, 5, 23};
        Arrays.sort(dirOrderArr);
        System.out.println("\nDas aufsteigende Array: ");
        for(int n : dirOrderArr) {
            System.out.println(n + "");
        }

        //12.Element suchen
        // Frage den Benutzer nach einer Zahl und gib an,
        // ob sie im Array {12, 34, 56, 78} enthalten ist.

        System.out.println("Geben Sie eine ganze Zahl an: ");
        int benutzerZahl = tastatur.nextInt();

        int[] untersuchteArr = {12, 34, 56, 78};
        boolean result = istBenutzerZahlPresent(untersuchteArr, benutzerZahl);
        System.out.printf("\n\nGibt es %d im Array: %b.\n", benutzerZahl, result);


        //13.Duplikate finden
        // Finde doppelte Elemente im Array {2, 5, 7, 2, 9, 5, 10}.
        int [] dopplArr = {2, 5, 7, 2, 9, 5, 10};
        System.out.printf("\nGibt es doppelte Elemente im Array? - %b.\n" ,suchenDoppelteElemente(dopplArr));

        //14.Häufigkeit zählen
        // Zähle, wie oft jedes Element im Array {1, 2, 2, 3, 3, 3} vorkommt.
        int[] duplicatedArr = {1, 2, 2, 3, 3, 3};
        Map<Integer, Integer> map = new HashMap<>();
        for(int i : duplicatedArr) {
            if(map.containsKey(i)) {
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }
        }
        map.forEach((key, value) -> {
           System.out.printf("\nElement = %d vorkommt = %d mal.\n", key, value);
        });

        //Schwer (15–20)
        //15.Array rotieren
        // Verschiebe alle Elemente um eine Position nach rechts.
        // Das letzte Element wird zum ersten.
        int[] rotiertesArray = {1, 2, 3, 4, 5};
        NeueArrayUebung rotate = null;
        rotate.rightRotate(rotiertesArray, 1, rotiertesArray.length);
        rotate.printArr(rotiertesArray, rotiertesArray.length);

        //16.
        //Zweitgrößtes Element finden Finde das zweitgrößte Element in einem Array.
        //17.
        //Arrays vergleichen Vergleiche zwei Arrays auf Gleichheit (Inhalt und Reihenfolge).
        //18.
        //Palindrom-Array prüfen Prüfe, ob ein Array ein Palindrom ist (vorwärts = rückwärts).
        //19.
        //Nur eindeutige Elemente behalten Erstelle ein neues Array, das nur eindeutige Elemente enthält. Beispiel: {1, 2, 2, 3} → {1, 2, 3}
        //20.
        //Mittelwert zweier Hälften vergleichen Vergleiche den Durchschnitt der ersten und zweiten Hälfte eines Arrays. Gib aus, welche Hälfte im Durchschnitt größer ist.
    }

    private static boolean istBenutzerZahlPresent(int[] arr, int zahl) {
        boolean result = IntStream.of(arr).anyMatch(x -> x == zahl);
        return result;
    }

    private static boolean suchenDoppelteElemente(int[] arr){
        for(int i = 0; i < arr.length - 1; i++) {
            for(int j = i + 1; j < arr.length; j++){
                if(arr[i] == arr[j])
                    return true;
            }
        }
        return false;
    }
    
    //15.
    public static void rightRotate(int[] arr, int d, int n) {
        for (int i = n; i > d; i--) {
            rightRotatebyOne(arr, n);
        }
    }
    
    public static void rightRotatebyOne(int[] arr, int n){
        int i, temp;
        temp = arr[0];
        for (i = 0; i< n - 1; i++){
            arr[i] = arr[i + 1];
        }
        arr[i] = temp;
    }
    
    public static void printArr(int[] arr, int n){
        for(int i = 0; i < n; i++){
            System.out.printf(arr[i] + " ");
        }
    }
}
