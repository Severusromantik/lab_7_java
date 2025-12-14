import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.function.IntPredicate;

public class LambdaPrimeReverse {

    // Функція, що перевіряє число на простоту
    private static final IntPredicate isPrime = number -> {
        if (number < 2) {
            return false;
        }
        return IntStream.rangeClosed(2, (int) Math.sqrt(number))
                .noneMatch(i -> number % i == 0);
    };

    // Допоміжна функція для обертання числа
    private static int reverseNumber(int number) {
        int reversed = 0;
        int temp = number;
        while (temp != 0) {
            reversed = reversed * 10 + temp % 10;
            temp /= 10;
        }
        return reversed;
    }

    /**
     * Лямбда-функція, що визначає кількість "надпростих чисел"
     * у діапазоні [1, limit], де "надпросте" = просте і обернене просте.
     */
    public static long countPrimeReversePrimes(int limit) {
        // Використовуємо Stream API для генерації діапазону та фільтрації
        return IntStream.rangeClosed(1, limit)
                .filter(isPrime) // Фільтруємо, залишаючи лише прості числа
                .filter(n -> isPrime.test(reverseNumber(n))) // Фільтруємо, залишаючи ті, чиє обернене значення також просте
                .peek(n -> System.out.println("Знайдено надпросте (обернене): " + n))
                .count(); // Рахуємо результат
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
            long count = countPrimeReversePrimes(number);
            System.out.println("---");
            System.out.println("Загальна кількість надпростих чисел (обернених): " + count);
        }
        scanner.close();
    }
}