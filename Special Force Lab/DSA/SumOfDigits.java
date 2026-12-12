public class SumOfDigits {

    public static void main(String[] args) {
        int num = 12345;
        int sum = 0;
        num = Math.abs(num);

        while (num > 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }
    System.out.println("Sum of digits: " + sum);
    }
}