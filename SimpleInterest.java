public class SimpleInterest {
    public static void main(String[] args) {
        double principal = 5000;
        double rate = 5;
        double time = 1;

        double interest = (principal * rate * time) / 100;

        System.out.println("Principal = " + principal);
        System.out.println("Rate = " + rate + "%");
        System.out.println("Time = " + time + " year");
        System.out.println("Simple Interest = " + interest);
    }
}
