public class Zahlen {

    public static void main(String[] args) {
        int[] zahlen = new int[10];

        for (int i = 0; i < zahlen.length; i++) {
            zahlen[i] = (i + 1) - 1;
            System.out.println(zahlen[i]);
        }
    }
}
