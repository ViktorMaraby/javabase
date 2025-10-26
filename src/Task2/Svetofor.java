package Task2;

import java.util.Random;

public class Svetofor {
    public static void main(String[] args) {

        Random random = new Random();

        // Генерируем случайное число от 0 до 2
        int colorCode = random.nextInt(3);

        System.out.println("=== СВЕТОФОР ===");
        System.out.println("Код цвета: " + colorCode);

        // Определяем цвет по коду
        if (colorCode == 0) {
            System.out.println(" КРАСНЫЙ - СТОП!");
        } else if (colorCode == 1) {
            System.out.println(" ЗЕЛЕНЫЙ - МОЖНО ЕХАТЬ!");
        } else if (colorCode == 2) {
            System.out.println(" ЖЕЛТЫЙ - ПРИГОТОВИТЬСЯ!");
        }
    }
}
