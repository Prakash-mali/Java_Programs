public class Even {
   
    public static void main(String[] args) {

        int checkParity = 17;
        String parityResult = (checkParity % 2 == 0) ? "Even" : "Odd";
        System.out.println(parityResult);

        int checkSign = -45;
        String signResult;
        if (checkSign > 0) {
            signResult = "Positive";
        } else if (checkSign < 0) {
            signResult = "Negative";
        } else {
            signResult = "Zero";
        }
        System.out.println(signResult);
    }
}


