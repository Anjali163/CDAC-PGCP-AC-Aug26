public class ArmstrongNumber {

    public static void main(String[] args) {
        int num = 153;
        int original = num;
        int sum = 0;

        int digits = String.valueOf(num).length();
        while (num > 0) {
            int rem = num % 10;
            sum += (int) Math.pow(rem, digits);
            num = num / 10;
        }

        if (sum == original) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not Armstrong Number");
        }
    }
}