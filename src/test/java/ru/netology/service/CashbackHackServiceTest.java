package ru.netology.service;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CashbackHackServiceTest {

    @Test
    public void shouldCalculateRemain() {

        CashbackHackService service = new CashbackHackService();

        // Пользователь потратил 900 рублей
        int amount = 900;

        // Вызываем метод
        int actual = service.remain(amount);

        // Ожидаем,что нужно доплатить 100
        int expected = 100;


        Assert.assertEquals(expected, actual);
    }

    @Test
    public void shouldReturnZeroIfAlready1000() {

        CashbackHackService service = new CashbackHackService();

        // Входные данные: пользователь уже потратил 1000   рублей
        int amount = 1000;

        // Вызываем метод
        int actual = service.remain(amount);

        // Ожидаем 0 (здесь и будет баг)
        int expected = 0;


        Assert.assertEquals(expected, actual);
    }
}