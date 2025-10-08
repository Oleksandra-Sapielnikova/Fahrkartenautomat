import java.util.Scanner;

public class A624_Urlaub {
    public static void main (String[] args){
        Scanner tastatur = new Scanner(System.in);

        //Reisebudget eingeben
        System.out.print("Geben Sie Ihr gesamtes Reisebudget an: ");
        int reisebudget = tastatur.nextInt();

        //Reserve 10% berechnen -> bestimmt ins Methode
        double reserve = reisebudget * 0.1;
        System.out.printf("Ihre Reserve beträgt: %.2f€\n\n", reserve);

        //Land auswählen -> bestimmt ins Methode
        System.out.println("Welches Land wollen Sie auswählen?\n" +
                "D: Dänemark\n" +
                "E: England\n" +
                "J: Japan\n" +
                "S: Schweiz\n" +
                "U: USA\n\n");
        String landBuchstabe = tastatur.next();
       // System.out.print("Eingabe: " + landBuchstabe);

        //sowohl Groß als auch Kleinbuchstaben akzeptiert werden
        switch(landBuchstabe.toUpperCase()) {
            case "D":
                System.out.print("Jo, Dännies!");
                break;

            case "E":
                System.out.print("Jo, Lads!");
                break;

            case "J":
                System.out.print("Jo, ihr Lieben!");
                break;

            case "S":
                System.out.print("Jo, Kartoffeln!");
                break;

            case "U":
                System.out.print("Jo, Yunkies!");
                break;

            default:
                System.out.print("Oupsie, falsche Eingabe! Mögliche Optionen sind: D, E, J, S, U.");
                break;
        }



    }
}
