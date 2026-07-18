public class Shift {
    
    public static void main(String[] args) {

        int bitNum = 8;
        System.out.println(bitNum << 2);

        int positiveNum = 32;
        int negativeNum = -32;
        System.out.println(positiveNum >> 2);
        System.out.println(negativeNum >> 2);

        System.out.println(positiveNum >>> 2);
        System.out.println(negativeNum >>> 2);

    }
}


