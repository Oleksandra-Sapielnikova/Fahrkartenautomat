public class Arraystesten {
    public static void main (String[] args){
        int[] zahlen = {1, 6, 3, 7, 2, 2, 4, 8};

//        for (int i=0;  i<=zahlen.length;  i++) {
//            System.out.print(zahlen[i] + ", ");
//        }

        for (int i=1; i<zahlen.length; i=i+2) {
            System.out.print(zahlen[i] + ",");
        }
    }

}
