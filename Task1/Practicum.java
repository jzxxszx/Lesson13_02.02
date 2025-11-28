package Task1;

import java.util.HashMap;
import java.util.Map;

public class Practicum {
    public static void main(String[] args) {
        // хеш-таблица содержит информацию о количестве жителей в разных городах
        Map<String, Integer> citiesPopulation = new HashMap<>();
        citiesPopulation.put("Москва", 12_655_050);
        citiesPopulation.put("Лондон", 8_961_989);
        citiesPopulation.put("Нью-Йорк", 8_804_190);

        // попытаемся узнать, каким будет население Парижа через год
        String city = "Париж";
        Integer cityPopulation = citiesPopulation.get(city);
        System.out.println(citiesPopulation.containsKey(city) ? "Через 1 год население города " + city + " будет: " + (int) (cityPopulation * 1.01) : "Такого города нет в Map");
    }
}