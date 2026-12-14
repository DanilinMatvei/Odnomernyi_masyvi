import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        String[] products = {"Хлеб",  "Молоко", "Гречка"};
        int[] prices = {14, 50, 80 };

        // Вывод списка товаров
        System.out.println("Список возможных товаров для покупки:");
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i] + " " + prices[i] + " руб/шт");
        }

        // Массив-корзина: индекс = номер товара, значение = количество
        int[] basket = new int[products.length];
        int sumProducts = 0;

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите товар и количество или введите end");
            String inputString = scanner.nextLine().trim();

            if (inputString.equals("end")) {
                break;
            }

            String[] parts = inputString.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Ошибка: введите номер товара и количество через пробел.");
                continue;
            }

            int productNumber;
            int productCount;
            try {
                productNumber = Integer.parseInt(parts[0]) - 1; // приводим к 0-индексации
                productCount  = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: номер товара и количество должны быть числами.");
                continue;
            }

            if (productNumber < 0 || productNumber >= products.length) {
                System.out.println("Ошибка: товара с таким номером нет.");
                continue;
            }

            if (productCount <= 0) {
                System.out.println("Ошибка: количество должно быть положительным.");
                continue;
            }

            int currentPrice = prices[productNumber];
            basket[productNumber] += productCount;      // накапливаем
            sumProducts += currentPrice * productCount; // обновляем итог
        }

        // Вывод корзины
        System.out.println();
        System.out.println("Ваша корзина:");
        for (int i = 0; i < products.length; i++) {
            if (basket[i] > 0) {
                int itemSum = basket[i] * prices[i];
                System.out.println(products[i] + " "
                        + basket[i] + " шт "
                        + prices[i] + " руб/шт "
                        + itemSum + " руб в сумме");
            }
        }
        System.out.println("Итого " + sumProducts + " руб");
    }
}