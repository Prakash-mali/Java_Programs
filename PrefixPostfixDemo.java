public class PrefixPostfixDemo {

    public static void main(String[] args) {

        int x = 5;
        int preIncrement = ++x;
        System.out.println(x);
        System.out.println(preIncrement);

        int y = 5;
        int postIncrement = y++;
        System.out.println(y);
        System.out.println(postIncrement);

        int m = 5;
        int preDecrement = --m;
        System.out.println(m);
        System.out.println(preDecrement);

        int n = 5;
        int postDecrement = n--;
        System.out.println(n);
        System.out.println(postDecrement);
    }
}


