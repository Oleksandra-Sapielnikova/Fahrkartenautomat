import java.util.Scanner;

public class A5_1_2_Algorithmen_planen {
    public static void main(String[] args) {
        Scanner tastatur = new Scanner(System.in);

        int alter, start, end;
        //Uebung 1
        System.out.println("Geben Sie bitte ihr Alter ein: ");
        alter = tastatur.nextInt();

        for (int i = 2; i <= alter; i += 2) {
            System.out.println(i);
        }

        //Uebung 2
        System.out.print("Eingabe von Zahl 1: ");
        start = tastatur.nextInt();

        System.out.print("Eingabe von Zahl 2: ");
        end = tastatur.nextInt();

        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }

        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }

    }
}
