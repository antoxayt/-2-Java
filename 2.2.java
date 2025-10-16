import java.util.*;

public class CarModelsExample {
    public static void main(String[] args) {
        // Создаем список с дубликатами
        List<String> carModels = new ArrayList<>(Arrays.asList(
            "Toyota Camry", "BMW X5", "Tesla Model S", "Toyota Camry",
            "Audi A4", "Tesla Model 3", "BMW X5", "Mercedes C-Class"
        ));
        
        System.out.println("Исходный список: " + carModels);
        
        // Удаляем дубликаты и сортируем в обратном алфавитном порядке
        List<String> uniqueModels = removeDuplicatesAndSort(carModels);
        System.out.println("Без дубликатов (обратная сортировка): " + uniqueModels);
        
        // Сохраняем в Set
        Set<String> carSet = new HashSet<>(uniqueModels);
        System.out.println("Set: " + carSet);
        
        // Заменяем "Tesla" на "ЭЛЕКТРОМОБИЛЬ"
        replaceTeslaWithElectric(carSet);
        System.out.println("После замены Tesla: " + carSet);
    }
    
    public static List<String> removeDuplicatesAndSort(List<String> models) {
        // Используем TreeSet для удаления дубликатов и сортировки
        Set<String> uniqueSet = new TreeSet<>(Collections.reverseOrder());
        uniqueSet.addAll(models);
        
        return new ArrayList<>(uniqueSet);
    }
    
    public static void replaceTeslaWithElectric(Set<String> models) {
        // Создаем временный список для модификации
        List<String> tempList = new ArrayList<>();
        
        for (String model : models) {
            if (model.contains("Tesla")) {
                tempList.add(model.replace("Tesla", "ЭЛЕКТРОМОБИЛЬ"));
            } else {
                tempList.add(model);
            }
        }
        
        models.clear();
        models.addAll(tempList);
    }
}