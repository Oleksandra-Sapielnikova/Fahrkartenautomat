import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        char[] palindrom = new char[5];

        System.out.println("Geben Sie 5 Zeichen ein (durch Leerzeichen getrennt): ");

        for (int i = 0; i < palindrom.length; i++) {
            palindrom[i] = tastatur.next().charAt(0);
        }

        for (int i = palindrom.length - 1; i >= 0; i--) {
            System.out.println(palindrom[i]);
        }
    }
}
