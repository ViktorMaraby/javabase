package Task2;

import java.util.Scanner;
public class Moika {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите количество тарелок: ");
        int plates = scanner.nextInt();

        System.out.print("Введите количество моющего средства: ");
        double detergent = scanner.nextDouble();

        final double DETERGENT_PER_PLATE = 0.5;

        System.out.println("\n=== ПРОЦЕСС МОЙКИ ТАРЕЛОК ===");

        for (int i = 1; i <= plates; i++) {
            if (detergent >= DETERGENT_PER_PLATE) {
                detergent -= DETERGENT_PER_PLATE;
                System.out.printf("Тарелка %d помыта. Осталось средства: %.2f%n", i, detergent);
            } else {
                System.out.printf("Недостаточно средства для тарелки %d!%n", i);
                System.out.printf("Осталось непомытых тарелок: %d%n", plates - i + 1);
                break;
            }
        }

        System.out.println("\n=== МОЙКА ЗАВЕРШЕНА ===");
        System.out.printf("Остаток моющего средства: %.2f%n", detergent);
    }
}


