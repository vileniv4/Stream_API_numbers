package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("Без Stream API код получается длиннее, но понятнее");

        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        // Объявили переменную filtered как ArrayList
        List<Integer> filtered = new ArrayList<>();

        // Проходим по всем элементам
        for (Integer num : intList) {
            if (num > 0 && num % 2 == 0) {
                filtered.add(num);
            }
        }

        // Сортируем
        Collections.sort(filtered);

        // Выводим
        for (Integer num : filtered) {
            System.out.println(num);
        }
    }
}
