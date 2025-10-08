public class UngeradeZahlen {

    public static void main(String[] args) {
        int[] zahlen = new int[10];

        for (int i = 0; i < zahlen.length; i++) {
            zahlen[i] = i * 2 + 1;
            System.out.println(zahlen[i]);
        }
    }
}
