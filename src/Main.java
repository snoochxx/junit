import java.util.Scanner;

public class Main {
    // Метод 1. Сложение
    public static int mul(int a, int b) {
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }
    // Метод 2. Рекурсия
    public static int mul2(int a, int b) {
        if (b == 0) return 0;
        return a + mul2(a, b - 1);
    }
    // Метод 3. Битовые операции
    public static int mul3(int a, int b) {
        int result = 0;
        while (b > 0) {
            if ((b & 1) == 1) {
                result += a;
            }
            a <<= 1;
            b >>= 1;
        }
        return result;
    }
    // Метод 4. Быстрая рекурсия
    public static int mul4(int a, int b) {
        if (b == 0) return 0;
        if (b % 2 == 0) {
            return mul4(a + a, b / 2); // удвоение a, уменьшение b
        } else {
            return a + mul4(a, b - 1);
        }
    }
    // Метод 5. С помощью массивов
    public static int mul5(int a, int b) {
        int[] arr = new int[b];
        int result = 0;
        for (int i = 0; i < b; i++) {
            arr[i] = a;
            result += arr[i];
        }
        return result;
    }
    // Метод 6. Через степень (результат приблизителен)
    public static int mul6(int a, int b) {
        double result = Math.exp(Math.log(a) + Math.log(b));
        return (int)Math.round(result);
    }
    // Метод 7. Через сумму квадратов
    public static int square(int x) {
        int result = 0;
        for (int i = 0; i < x; i++) {
            result += x;
        }
        return result;
    }
    public static int mul7(int a, int b) {
        int sumSquare = square(a + b);
        int aSquare = square(a);
        int bSquare = square(b);
        return (sumSquare - aSquare - bSquare) / 2;
    }
    // Метод main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int a = sc.nextInt();
        System.out.print("Введите второе число: ");
        int b = sc.nextInt();
        System.out.println("Результат 1-го метода : " + mul(a, b));
        System.out.println("Результат 2-го метода: " + mul2(a, b));
        System.out.println("Результат 3-го метода: " + mul3(a, b));
        System.out.println("Результат 4-го метода: " + mul4(a, b));
        System.out.println("Результат 5-го метода: " + mul5(a, b));
        System.out.println("Результат 6-го метода: " + mul6(a, b));
        System.out.println("Результат 7-го метода: " + mul7(a, b));
    }
}