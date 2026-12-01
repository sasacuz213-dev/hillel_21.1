package app;

import java.util.Arrays;

public class ArrayUtils {

    @MethodInfo(
            name = "findMax",
            returnType = "int",
            description = "Знаходить максимальне значення у цілочисельному масиві"
    )
    @Author(firstName = "Олена", lastName = "Коваленко")
    public int findMax(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Масив не може бути порожнім");
        }
        int max = array[0];
        for (int value : array) {
            if (value > max) {
                max = value;
            }
        }
        return max;
    }

    @MethodInfo(
            name = "calculateAverage",
            returnType = "double",
            description = "Обчислює середнє арифметичне елементів масиву"
    )
    @Author(firstName = "Іван", lastName = "Мельник")
    public double calculateAverage(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Масив не може бути порожнім");
        }
        long sum = 0;
        for (int value : array) {
            sum += value;
        }
        return (double) sum / array.length;
    }

    @MethodInfo(
            name = "reverseArray",
            returnType = "int[]",
            description = "Повертає новий масив із переставленими у зворотному порядку елементами"
    )
    @Author(firstName = "Олена", lastName = "Коваленко")
    public int[] reverseArray(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Масив не може бути null");
        }
        int[] reversed = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reversed[i] = array[array.length - 1 - i];
        }
        return reversed;
    }
}
