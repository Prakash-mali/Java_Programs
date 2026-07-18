public class Formula {
   
    public static void main(String[] args) {

        int rawVal = -15;
        int absVal = (rawVal < 0) ? -rawVal : rawVal;
        System.out.println(absVal);

        double obtained = 450;
        double totalMax = 600;
        double percentage = (obtained / totalMax) * 100;
        System.out.println(percentage);

        double num1 = 75.5;
        double num2 = 82.0;
        double num3 = 91.5;
        double average = (num1 + num2 + num3) / 3;
        System.out.println(average);

        int sub1 = 85;
        int sub2 = 90;
        int sub3 = 78;
        int totalMarks = sub1 + sub2 + sub3;
        System.out.println(totalMarks);

        double basicSalary = 50000;
        double hra = 0.40 * basicSalary;
        double da = 0.20 * basicSalary;
        double pfAllowance = 0.12 * basicSalary;
        double grossSalary = basicSalary + hra + da;
        double netSalary = grossSalary - pfAllowance;
        System.out.println(netSalary);

        double costPrice = 1200;
        double sellingPrice = 1500;
        if (sellingPrice > costPrice) {
            System.out.println("Profit: " + (sellingPrice - costPrice));
        } else if (costPrice > sellingPrice) {
            System.out.println("Loss: " + (costPrice - sellingPrice));
        } else {
            System.out.println("No Profit No Loss");
        }

        double originalPrice = 2500;
        double discountPercent = 15;
        double discountAmount = (discountPercent / 100) * originalPrice;
        double discountedPrice = originalPrice - discountAmount;
        System.out.println(discountedPrice);

        double baseAmount = 10000;
        double gstRate = 18;
        double gstAmount = (baseAmount * gstRate) / 100;
        double totalWithGst = baseAmount + gstAmount;
        System.out.println(totalWithGst);

        double principal = 500000;
        double annualRate = 8.5;
        double monthlyRate = (annualRate / 12) / 100;
        int totalMonths = 36;
        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, totalMonths)) / (Math.pow(1 + monthlyRate, totalMonths) - 1);
        System.out.println(emi);

        double travelDistance = 150;
        double travelTime = 3;
        double speed = travelDistance / travelTime;
        System.out.println(speed);

        double targetSpeed = 60;
        double TargetTime = 2.5;
        double distance = targetSpeed * TargetTime;
        System.out.println(distance);
    }
}


