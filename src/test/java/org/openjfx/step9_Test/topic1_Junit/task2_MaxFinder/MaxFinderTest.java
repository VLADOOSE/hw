package org.openjfx.step9_Test.topic1_Junit.task2_MaxFinder;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.openjfx.step9_Test.topic1_Junit.task1_DivisionCalculator.DivisionCalculator.divide;
import static org.openjfx.step9_Test.topic1_Junit.task2_MaxFinder.MaxFinder.findMax;

public class MaxFinderTest {
    @Test
    void oneElelementInArray(){
        int[] arr = new int[]{1};
        int res = findMax(arr);
        Assertions.assertEquals(1, res);
    }
    @Test
    void negativeNumbers(){
        int[] arr = new int[]{-1, -2, -3, -5, -4, -9, -7};
        int res = findMax(arr);
        Assertions.assertEquals(-1, res);
    }
    @Test
    void dubNumbers(){
        int[] arr = new int[]{-1, 1, 2, 3, 2, 2, 1, 3, 1};
        int res = findMax(arr);
        Assertions.assertEquals(3, res);
    }
    @Test
    void emptyArr(){//тут функция не возвращает ничего, так как массив пустой,
        // значит нужно добавить обработку пустого массива, чтоб выкидывало исключение к примеру
        int[] arr = new int[]{};
        int res = findMax(arr);
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> findMax(arr));
    }

    @Test
    void nullArr(){//Проверяем на обработку null
        Assertions.assertThrows(ArrayIndexOutOfBoundsException.class, () -> findMax(null));
    }
}
