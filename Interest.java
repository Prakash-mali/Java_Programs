public class Interest {
    public static void main(String[] args) {
        int principal=10000;
        int rate=2;
        int time=4;
        float si=(principal*time*time)/100;
        System.out.println("Simple Interest: "+si);
        int n=2;
        float ci=principal*(1+rate/n)^(n*time);
        System.out.println("Compound Interest :"+ci);
    }   
}
