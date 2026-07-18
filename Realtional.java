public class Realtional {
    
    public static void main(String[] args) {

        int num = 10;
        num += 5;
        System.out.println(num);
        num -= 3;
        System.out.println(num);
        num *= 2;
        System.out.println(num);
        num /= 4;
        System.out.println(num);
        num %= 5;
        System.out.println(num);

        int x = 10;
        int y = 20;
        System.out.println(x == y);
        System.out.println(x != y);
        System.out.println(x > y);
        System.out.println(x < y);
        System.out.println(x >= y);
        System.out.println(x <= y);

        boolean a = true;
        boolean b = false;
        System.out.println(a && b);

        System.out.println(a || b);

        System.out.println(!a);

        int mask1 = 12; 
        int mask2 = 25; 
        System.out.println(mask1 & mask2);

        System.out.println(mask1 | mask2);
    }
}


