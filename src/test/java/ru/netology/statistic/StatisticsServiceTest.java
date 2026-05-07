package ru.netology.statistic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatisticsServiceTest {
    StatisticsService service = new StatisticsService();

    @Test
    void findMax() {

        long[] incomesInBillions = {12, 5, 8, 4, 3, 8, 6, 11, 11, 12};
        long expected = 12;

        long actual = service.findMax(incomesInBillions);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    void findWhereMaxNoFirstIndexTest() {
        long[] incomesInBillions = {1, 5, 8, 4, 3, 8, 6, 11, 11, 12};
        long expected = 12;

        long actual = service.findMax(incomesInBillions);

        Assertions.assertEquals(expected, actual);
    }
}