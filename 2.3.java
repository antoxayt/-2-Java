import java.util.*;

class Car implements Comparable<Car> {
    private String VIN;
    private String model;
    private String manufacturer;
    private int releaseYear;
    private int mileage;
    private double price;
    
    public Car(String VIN, String model, String manufacturer, int releaseYear, int mileage, double price) {
        this.VIN = VIN;
        this.model = model;
        this.manufacturer = manufacturer;
        this.releaseYear = releaseYear;
        this.mileage = mileage;
        this.price = price;
    }
    
    // Геттеры
    public String getVIN() { return VIN; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getReleaseYear() { return releaseYear; }
    public int getMileage() { return mileage; }
    public double getPrice() { return price; }
    
    // Переопределение equals и hashCode
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Car car = (Car) obj;
        return Objects.equals(VIN, car.VIN);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(VIN);
    }
    
    // Реализация Comparable для сортировки по году выпуска (от новых к старым)
    @Override
    public int compareTo(Car other) {
        return Integer.compare(other.releaseYear, this.releaseYear);
    }
    
    @Override
    public String toString() {
        return String.format("Car{VIN='%s', model='%s', year=%d, mileage=%d, price=%.2f}", 
                           VIN, model, releaseYear, mileage, price);
    }
}

public class CarEqualsHashCodeExample {
    public static void main(String[] args) {
        // Создаем HashSet для хранения автомобилей
        Set<Car> carSet = new HashSet<>();
        
        // Создаем автомобили (включая дубликаты по VIN)
        Car car1 = new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000.0);
        Car car2 = new Car("VIN002", "X5", "BMW", 2022, 15000, 65000.0);
        Car car3 = new Car("VIN001", "Corolla", "Toyota", 2019, 60000, 20000.0); // Дубликат VIN
        Car car4 = new Car("VIN003", "Model S", "Tesla", 2023, 10000, 85000.0);
        
        // Добавляем в HashSet
        System.out.println("Добавляем автомобили в HashSet:");
        System.out.println("car1 добавлен: " + carSet.add(car1));
        System.out.println("car2 добавлен: " + carSet.add(car2));
        System.out.println("car3 добавлен: " + carSet.add(car3)); // Должен вернуть false
        System.out.println("car4 добавлен: " + carSet.add(car4));
        
        System.out.println("\nАвтомобили в HashSet:");
        for (Car car : carSet) {
            System.out.println(car);
        }
        
        // Демонстрация сортировки
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);
        
        System.out.println("\nОтсортированные автомобили (от новых к старым):");
        for (Car car : carList) {
            System.out.println(car);
        }
    }
}