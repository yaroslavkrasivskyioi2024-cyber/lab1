import java.util.Scanner;

public class Main {

    // Обчислення n-го числа Фібоначчі
    public static long fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        long a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b; // нове число Фібоначчі
            a = b;
            b = c;
        }
        return b;
    }

    // Перевірка, чи число можна подати як w^3 + 1
    public static boolean isCubePlusOne(long value) {
        long candidate = value - 1;
        if (candidate < 0) return false;
        long w = Math.round(Math.cbrt(candidate));
        return w * w * w == candidate;
    }

    public static void main(String[] args) {
        int N;

        // Зчитування N з аргументів або з консолі
        if (args.length > 0) {
            N = Integer.parseInt(args[0]);
        } else {
            Scanner sc = new Scanner(System.in);
            System.out.print("Введіть N: ");
            N = sc.nextInt();
        }

        // Перевірка чисел Фібоначчі
        for (int i = 0; i < N; i++) {
            long val = fib(i);
            System.out.print("Fib(" + i + ") = " + val + " -> ");
            if (isCubePlusOne(val)) {
                System.out.println("можна подати як w^3 + 1");
            } else {
                System.out.println("не підходить");
            }
        }
    }
}

