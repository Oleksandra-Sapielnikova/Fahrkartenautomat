import java.util.Scanner;

public class A11_Uebung {
    public static void main(String[] args) {

        //Übung 1
        int cent = 70;
        double maximum = 95.50;
        cent = 80;
        maximum = 99.78;

        Scanner tastatur = new Scanner(System.in);

        System.out.println("Cents: " + cent);
        System.out.println("Maximum: " + maximum);

        //Übung 2

        boolean status = true;
        short number = -1000;
        float number2 = 1.255F;
        char zeichen = '#';
        byte byteNumber = 8;
        long longNumber = 2147483648L;

        System.out.println("Boolean: " + status);
        System.out.println("Short: " + number);
        System.out.println("Float: " + number2);
        System.out.println("Char: " + zeichen);
        System.out.println("Byte: " + byteNumber);
        System.out.println("Long: " + longNumber);

        //Übung 3

        String satz = "Montag ist da!";
        System.out.println("String: " + satz);
        final int CHECK_NR = 8765;
        System.out.println("Konstanta: " + CHECK_NR);

        // OPERATOREN

        //Übung 1

        int ergebnis = 4 + 8 * 9 - 1;

        System.out.println("Ergebnis1: " + ergebnis);

        int zaehler = 1;
        zaehler++;

        System.out.println("Ergebnis2: " + zaehler);

        int division = 22 / 6;
        System.out.println("Division: " + division);

//int beispiel;
//int a = 1;
//beispiel = 5 + ++a;
//
//System.out.println("Beispiel: " + beispiel);

        int a = 2;
        System.out.println(a);
        System.out.println(a++);
        System.out.println(a);
        System.out.println(++a);


        //Übung2

        //&&
        //false&&false -> false
        //false&&true -> false
        //true&&false -> false
        //true&&true -> true

        //||
        //false||false -> false
        //false||true -> true
        //true||false -> true
        //true||true -> true

        //Übung3

        int schalter = 10;
        boolean schalterErgebnis = schalter > 7 && schalter < 12;
        System.out.println("Schalter: " + schalterErgebnis);

        boolean schalterOderErgebnis = schalter != 10 || schalter == 12;
        System.out.println("Schalter: " + schalterOderErgebnis);

        //Übung4
String omaString = "Meine Oma " + "fährt im " + "Hühnerstall Motorrad.";
System.out.println(omaString);
    }
}