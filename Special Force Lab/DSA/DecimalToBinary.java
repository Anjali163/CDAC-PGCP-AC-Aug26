public class DecimalToBinary {

    public static void main(String[] args) {
        int num = 10;
        int original = num;

        StringBuilder binary = new StringBuilder();
        if (num == 0) {
            binary.append(0);
        }
        while (num > 0) {
            int rem = num % 2;
            binary.append(rem);
            num = num / 2;
        }
    binary.reverse();
        System.out.println("Binary of " + original + " = " + binary);
    }
}