public class ASCII {
   
    public static void main(String[] args) {
        
        char initialChar = 'A';
        int asciiValue = (int) initialChar;
        System.out.println(asciiValue);

        int targetAscii = 66;
        char convertedChar = (char) targetAscii;
        System.out.println(convertedChar);

        boolean isJavaFun = true;
        boolean isFishFlying = false;
        System.out.println(isJavaFun);
        System.out.println(isFishFlying);
        System.out.println(isJavaFun && isFishFlying);
    }
}


