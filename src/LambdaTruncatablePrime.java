import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.function.IntPredicate;

public class LambdaTruncatablePrime {

    // Функція, що перевіряє число на простоту
    private static final IntPredicate isPrime = number -> {
        if (number < 2) {
            return false;
        }
        return IntStream.rangeClosed(2, (int) Math.sqrt(number))
                .noneMatch(i -> number % i == 0);
    };

    /**
     * Функціональний інтерфейс, що визначає, чи є число Right-Truncatable Prime.
     * Тут реалізується логіка з послідовним відкиданням.
     */
    private static final IntPredicate isRightTruncatablePrime = number -> {
        int temp = number;
        // Поки число більше 0, перевіряємо його "префікси"
        while (temp > 0) {
            // Використовуємо наш лямбда-предикат isPrime для перевірки
            if (!isPrime.test(temp)) {
                return false;
            }
            temp /= 10; // Відкидаємо останню цифру (перехід до наступного префікса)
        }
        return true;
    };

    /**
     * Лямбда-функція, що визначає кількість Right-Truncatable Primes
     * у діапазоні [1, limit].
     */
    public static long countTruncatablePrimes(int limit) {
        // Використовуємо Stream API для генерації діапазону та фільтрації
        return IntStream.rangeClosed(1, limit)
                .filter(isRightTruncatablePrime)
                .peek(n -> System.out.println("Знайдено надпросте (відкидання справа): " + n))
                .count();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введіть натуральне число (<= 1000): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Некоректний ввід.");
            return;
        }
        int number = scanner.nextInt();

        if (number <= 0 || number > 1000) {
            System.out.println("Число має бути в діапазоні [1, 1000].");
        } else {
            long count = countTruncatablePrimes(number);
            System.out.println("---");
            System.out.println("Загальна кількість надпростих чисел (відкидання справа): " + count);
        }
        scanner.close();
    }
}