package Task1;

import java.util.Scanner;

public class Ticket {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите возраст : ");
        int age = scanner.nextInt();
        scanner.close();
        if (age < 0) {
            System.out.println("Ошибка: Возраст не может быть отрицательным");
        } else if (age < 7) {
            System.out.println("Детский билет");
        } else if (age <= 17) {
            System.out.println("Подростковый билет");
        } else if (age <= 60) {
            System.out.println("Взрослый билет");
        } else {
            System.out.println("Пенсионный билет");
        }
    }
}
