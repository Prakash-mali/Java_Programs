public class Casting {
    public static void main(String[] args) {
        
        System.out.println("=== 21. IMPLICIT CASTING (Widening) ===");
        // Done automatically by Java: smaller type -> larger type
        int intNum = 100;
        double doubleNum = intNum; // Automatically converts int to double
        
        System.out.println("Original int value: " + intNum);
        System.out.println("Implicitly casted double value: " + doubleNum);
        System.out.println();


        System.out.println("=== 22. EXPLICIT CASTING (Narrowing) ===");
        // Must be done manually by user: larger type -> smaller type
        double piVal = 3.14159;
        int truncatedPi = (int) piVal; // Manually forces double into int (loses fraction)
        
        System.out.println("Original double value: " + piVal);
        System.out.println("Explicitly casted int value: " + truncatedPi);
        System.out.println();


        System.out.println("=== Data Loss Warning (Explicit Casting) ===");
        // Large values wrapped around due to bit limitations
        int largeInt = 130;
        byte smallByte = (byte) largeInt; // Byte range is -128 to 127
        
        System.out.println("Original int value: " + largeInt);
        System.out.println("Explicitly casted byte value (overflow): " + smallByte);
    }
}


