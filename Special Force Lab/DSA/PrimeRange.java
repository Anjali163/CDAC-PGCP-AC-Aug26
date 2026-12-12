public class PrimeRange {

    public static void main(String[] args) {
    int start = 1;
        int end = 50;

        for (int num = start; num <= end; num++) {
            boolean isPrime = true;

            if (num <= 1) {
                isPrime = false;
            }
            for (int i = 2; i <= num / i && isPrime; i++) {
                if (num % i == 0) {
                    isPrime = false;
                }
            }
            if (isPrime) {
                System.out.print(num + " ");
            }
        }
    }
}