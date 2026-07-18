public class Temperature {
    public static void main(String[] args) {
        float celsius= 23.5f;
        float faren=(celsius-32)*5/9;
        System.out.println("Farenheit: "+faren);
       double cel=(faren-32)/1.8;
        System.out.println("Celsius :"+cel);
    }
}
