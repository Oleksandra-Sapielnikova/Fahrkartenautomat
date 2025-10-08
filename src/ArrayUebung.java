public class ArrayUebung {
    public static void main (String args[]){
        int [] ganzzahlen;
        ganzzahlen = new int [1000];

        for (int i = 0; i < ganzzahlen.length; i++){
            ganzzahlen[i] = (i+1)*5;
        }

        for(int i = 0; i < ganzzahlen.length; i++){
            System.out.println(ganzzahlen[i]);
        }

    }
}
