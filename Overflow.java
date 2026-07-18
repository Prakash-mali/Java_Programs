public class Overflow {
    
    public static void main(String[] args) {

        int maxInt = Integer.MAX_VALUE;
        System.out.println(maxInt);

        int overflowInt = maxInt + 1;
        System.out.println(overflowInt);

        byte maxByte = Byte.MAX_VALUE;
        System.out.println(maxByte);

        byte overflowByte = (byte) (maxByte + 1);
        System.out.println(overflowByte);
    }
}


