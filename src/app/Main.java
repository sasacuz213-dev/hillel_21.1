package app;

import java.lang.reflect.Method;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        ArrayUtils utils = new ArrayUtils();
        int[] sampleArray = {10, 25, 5, 40, 15};

        System.out.println("Тестовий масив: " + Arrays.toString(sampleArray));
        System.out.println("==========================================");

        // Виклик методів та отримання результатів
        int maxResult = utils.findMax(sampleArray);
        double avgResult = utils.calculateAverage(sampleArray);
        int[] reversedResult = utils.reverseArray(sampleArray);

        // Рефлексія та вивід метаданих
        Method[] methods = ArrayUtils.class.getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(MethodInfo.class) && method.isAnnotationPresent(Author.class)) {
                MethodInfo info = method.getAnnotation(MethodInfo.class);
                Author author = method.getAnnotation(Author.class);

                System.out.println("Метод (Java): " + method.getName());
                System.out.println("  [MethodInfo] Назва: " + info.name());
                System.out.println("  [MethodInfo] Тип повернення: " + info.returnType());
                System.out.println("  [MethodInfo] Опис: " + info.description());
                System.out.println("  [Author] Автор: " + author.firstName() + " " + author.lastName());

                // Перевірка коректності метаданих відносно сигнатури методу
                String actualReturnType = method.getReturnType().getSimpleName();
                boolean isNameCorrect = info.name().equals(method.getName());
                boolean isReturnTypeCorrect = info.returnType().equals(actualReturnType);

                System.out.println("  [Перевірка] Назва збігається з методом: " + isNameCorrect);
                System.out.println("  [Перевірка] Тип повернення збігається з Java-типом ("
                        + actualReturnType + "): " + isReturnTypeCorrect);

                // Вивід результату роботи відповідного методу
                switch (method.getName()) {
                    case "findMax" -> System.out.println("  [Результат виконання]: " + maxResult);
                    case "calculateAverage" -> System.out.println("  [Результат виконання]: " + avgResult);
                    case "reverseArray" -> System.out.println("  [Результат виконання]: " + Arrays.toString(reversedResult));
                }

                System.out.println("------------------------------------------");
            }
        }
    }
}