import java.util.*;
import java.util.stream.Collectors;

public class CarStreamAPIExample {
    public static void main(String[] args) {
        // Создаем список автомобилей
        List<Car> cars = Arrays.asList(
            new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000.0),
            new Car("VIN002", "X5", "BMW", 2022, 15000, 65000.0),
            new Car("VIN003", "Model S", "Tesla", 2023, 10000, 85000.0),
            new Car("VIN004", "Civic", "Honda", 2019, 49000, 22000.0),
            new Car("VIN005", "A4", "Audi", 2021, 35000, 45000.0),
            new Car("VIN006", "Model 3", "Tesla", 2022, 25000, 55000.0),
            new Car("VIN007", "Corolla", "Toyota", 2018, 60000, 18000.0)
        );
        
        // 1. Фильтрация автомобилей с пробегом менее 50,000 км
        System.out.println("Автомобили с пробегом < 50,000 км:");
        List<Car> lowMileageCars = cars.stream()
            .filter(car -> car.getMileage() < 50000)
            .collect(Collectors.toList());
        lowMileageCars.forEach(System.out::println);
        
        // 2. Сортировка по цене (убывание) и три самые дорогие машины
        System.out.println("\nТри самые дорогие машины:");
        List<Car> top3Expensive = cars.stream()
            .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
            .limit(3)
            .collect(Collectors.toList());
        top3Expensive.forEach(System.out::println);
        
        // 3. Подсчет среднего пробега
        double averageMileage = cars.stream()
            .mapToInt(Car::getMileage)
            .average()
            .orElse(0.0);
        System.out.printf("\nСредний пробег всех машин: %.2f км%n", averageMileage);
        
        // 4. Группировка по производителям
        Map<String, List<Car>> carsByManufacturer = cars.stream()
            .collect(Collectors.groupingBy(Car::getManufacturer));
        
        System.out.println("\nАвтомобили по производителям:");
        carsByManufacturer.forEach((manufacturer, carList) -> {
            System.out.println(manufacturer + ": " + carList.size() + " автомобилей");
            carList.forEach(car -> System.out.println("  - " + car.getModel()));
        });
        
        // Дополнительно: более детальная статистика
        System.out.println("\nДетальная статистика по производителям:");
        carsByManufacturer.forEach((manufacturer, carList) -> {
            double avgPrice = carList.stream()
                .mapToDouble(Car::getPrice)
                .average()
                .orElse(0.0);
            double avgMileage = carList.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0.0);
            
            System.out.printf("%s: %d авто, средняя цена: $%.2f, средний пробег: %.0f км%n",
                manufacturer, carList.size(), avgPrice, avgMileage);
        });
    }
}