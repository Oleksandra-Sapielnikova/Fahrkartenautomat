public class A722_ArrayUebung {
    public static void main(String args[]) {

        // 1. Deklaration eines Arrays für ganze Zahlen.
        int[] ganzeZahlenArray;

        // 2. Initialisierung des Arrays mit 100 Elementen.
        ganzeZahlenArray = new int[100];

        // 3. Durchlaufen des gesamten Arrays und Ausgabe des Inhalts.
        for(int i = 0; i<ganzeZahlenArray.length; i++){
           // System.out.println(ganzeZahlenArray[i]);
        }

        // 4. Das Array mit allen ganzen Zahlen von 1 bis 100 befüllen.
        for(int i = 0; i<ganzeZahlenArray.length; i++){
            ganzeZahlenArray[i] = i + 1;
        }

        // 5. Geben Sie den Wert an der 89. Position des Arrays aus.
        System.out.println(ganzeZahlenArray[88]);

        // 6. Ändern Sie den Wert des Arrayelements mit dem Index 49 zu 1060.
        ganzeZahlenArray[49] = 1060;
       // System.out.println(ganzeZahlenArray[49]);

        // Außerdem ändern Sie den Wert an der ersten und der letzte Stelle des Arrays zu 2023.
        ganzeZahlenArray[0] = 2023;
        ganzeZahlenArray[ganzeZahlenArray.length-1] = 2023;
//        System.out.println(ganzeZahlenArray[0]);
//        System.out.println(ganzeZahlenArray[99]);

        // 7. Erneutes Ausgeben des Arrayinhalts.  Darstellung: Index und zugehöriger Inhalt (z.B. Index 6 - Inhalt: 7)
        for(int i = 0; i < ganzeZahlenArray.length; i++){
            System.out.println("Index " + i +" - Inhalt: " + ganzeZahlenArray[i]);
        }



        // 8. Berechnung des Durchschnitts aller Arrayelemente
        double summe = 0;
        for (int i = 0; i<ganzeZahlenArray.length; i++){
            summe += ganzeZahlenArray[i];
        }

        double durchschnitt = summe / ganzeZahlenArray.length;

        System.out.println("Durchschnitt: " + durchschnitt);

    }
}
