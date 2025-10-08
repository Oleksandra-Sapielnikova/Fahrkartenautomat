public class Lotto {
    public static void main(String[] args) {
        int[] lotto = {3, 7, 12, 18, 37, 42};

        System.out.print("[");
        for (int i = 0; i < lotto.length; i++) {
            System.out.print(" " + lotto[i] + " ");
        }
        System.out.print("]\n\n");

        int gesuchteZahlen = 39;
        boolean gefunden = false;
        for (int i = 0; i < lotto.length; i++) {
            if (gesuchteZahlen == lotto[i]) {
                gefunden = true;
                break;
            }
        }
        if (gefunden) {
            System.out.print("Die Zahl " + gesuchteZahlen + " ist in der Ziehung enthalten.");
        } else {
            System.out.print("Die Zahl " + gesuchteZahlen + " ist nicht in der Ziehung enthalten.");
        }
    }
}
