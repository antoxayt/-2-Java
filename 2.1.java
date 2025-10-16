import java.util.Arrays;
import java.util.Random;

public class CarArrayExample {
    public static void main(String[] args) {
        // Создаем массив с годами выпуска 50 случайных автомобилей
        int[] releaseYears = generateRandomReleaseYears(50);
        
        System.out.println("Все годы выпуска: " + Arrays.toString(releaseYears));
        
        // Выводим автомобили после 2015 года
        System.out.println("\nАвтомобили после 2015 года:");
        printCarsAfter2015(releaseYears);
        
        // Подсчитываем средний возраст
        double averageAge = calculateAverageAge(releaseYears);
        System.out.printf("\nСредний возраст автомобилей: %.2f лет%n", averageAge);
    }
    
    // Генерация случайных годов выпуска
    public static int[] generateRandomReleaseYears(int count) {
        Random random = new Random();
        int[] years = new int[count];
        for (int i = 0; i < count; i++) {
            years[i] = 2000 + random.nextInt(26); // от 2000 до 2025
        }
        return years;
    }
    
    // Вывод автомобилей после 2015 года
    public static void printCarsAfter2015(int[] years) {
        for (int year : years) {
            if (year > 2015) {
                System.out.println("Автомобиль " + year + " года выпуска");
            }
        }
    }
    
    // Подсчет среднего возраста
    public static double calculateAverageAge(int[] years) {
        int currentYear = 2024;
        double sum = 0;
        for (int year : years) {
            sum += (currentYear - year);
        }
        return sum / years.length;
    }
}