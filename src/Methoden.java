import java.util.Scanner;

public class Methoden {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);
        String name = nameEingabe(tastatur);
        int alter = alterEingabe(tastatur);

        infoAusgabe(name, alter);
    }

    public static String nameEingabe(Scanner tastatur) {
        System.out.println("Geben Sie Ihren Namen ein: ");
        String name = tastatur.next();
        return name;
    }

    public static int alterEingabe(Scanner tastatur) {

        System.out.println("Geben Sie Ihren Alter ein: ");
        int alter = tastatur.nextInt();

        return alter;
    }

    public static void infoAusgabe(String name, int alter) {
        System.out.println("Du bist " + name + " und du bist " + alter + " Jahre alt.");
    }

}
