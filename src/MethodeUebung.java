public class MethodeUebung {
    public static void main (String args[]){
        int[] array1 = {1, 2, 3, 4};
        int[] array2 = {5, 6, 7, 8};

        vergliech1(7, 3);
        vergliech1(14, 14);

        vergleich2(array1, array2);

    }
    public static void vergliech1(int a, int b) {
                if(a == b){
            System.out.println( "Die Zahlen sind gleich.");
        } else {
            System.out.println("Die Zahlen sind nicht gleich.");
        }
    }



    public static void vergleich2(int[] array1, int[] array2){
        //boolean gleich = true;
        for(int i = 0; i < array1.length; i++){
            if(array1[i] != array2[i]){
                System.out.println("Die Arrays sind nicht gleich.");
               // gleich = false;
                break;
            } else {
                System.out.println("Die Arrays sind gleich.");
            }
            //return gleich;
        }
    }
}
