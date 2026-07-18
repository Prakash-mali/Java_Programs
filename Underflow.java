public class Underflow {
    public static void main(String[] args) {

        int minInt = Integer.MIN_VALUE;
        System.out.println(minInt);

        int underflowInt = minInt - 1;
        System.out.println(underflowInt);

        byte minByte = Byte.MIN_VALUE;
        System.out.println(minByte);

        byte underflowByte = (byte) (minByte - 1);
        System.out.println(underflowByte);
    }
}
