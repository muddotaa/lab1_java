import java.util.Scanner;

public class Main {

    public static String toBase(int n, int base) {
        char[] digits = "0123456789ABCDEF".toCharArray();
        StringBuilder sb = new StringBuilder();

        do {
            int remainder = n % base;
            sb.append(digits[remainder]);
            n /= base;
        } while (n > 0);

        return sb.reverse().toString();
    }

    public static String toBinary(int n)      { return toBase(n, 2);  }
    public static String toOctal(int n)       { return toBase(n, 8);  }
    public static String toHexadecimal(int n) { return toBase(n, 16); }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Integer x = null;
            while (x == null) {
                System.out.print("Введіть ціле невід’ємне число в десятковій системі: ");
                if (!sc.hasNextInt()) {
                    System.out.println("Помилка: потрібно ввести ціле число. Спробуйте ще раз.");
                    sc.next();
                    continue;
                }
                int val = sc.nextInt();
                if (val < 0) {
                    System.out.println("Число має бути невід’ємним. Спробуйте ще раз.");
                } else {
                    x = val;
                }
            }

            System.out.println("Десяткове:      " + x);
            System.out.println("Двійкова:       " + toBinary(x));
            System.out.println("Вісімкова:      " + toOctal(x));
            System.out.println("Шістнадцяткова: " + toHexadecimal(x));
        }
    }
}