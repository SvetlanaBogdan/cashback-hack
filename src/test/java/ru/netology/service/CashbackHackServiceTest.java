package ru.netology.service;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CashbackHackServiceTest {

    @Test
    public void shouldCalculateRemain() {

        CashbackHackService service = new CashbackHackService();

        // Входные данные: пользователь потратил 900 рублей
        int amount = 900;

        // Вызываем тестируемый метод
        int actual = service.remain(amount);

        // Ожидаемый результат: чтобы получить кэшбек,
        // нужно потратить ещё 100 рублей (до 1000)
        int expected = 100;

        Assert.assertEquals(actual, expected);
    }

    @Test
    public void shouldReturnZeroIfAlready1000() {

        CashbackHackService service = new CashbackHackService();

        // Входные данные: пользователь уже потратил 1000   рублей
        int amount = 1000;

        // Вызываем тестируемый метод
        int actual = service.remain(amount);

        // Ожидаемый результат:
        // если сумма кратна 1000, ничего докупать не нужно → 0
        int expected = 0;


        Assert.assertEquals(actual, expected);
    }
}