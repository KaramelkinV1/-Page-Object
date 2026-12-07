package ru.netology.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.netology.data.DataHelper.*;

class MoneyTransferTest {
    DashboardPage dashboard;

    @BeforeEach
    void setUp() {
        var loginPage = open("http://localhost:9999", LoginPage.class);
        var verificationPage = loginPage.validLogin(getAuthInfo());
        dashboard = verificationPage.validVerify(getVerificationCode());
    }

    @Test
    void shouldTransferFromFirstToSecond() {
        var first = getFirstCard();
        var second = getSecondCard();
        int firstBefore = dashboard.getCardBalance(first);
        int secondBefore = dashboard.getCardBalance(second);
        int amount = generateValidAmount(firstBefore);

        dashboard = dashboard.selectCardToTransfer(second)
                .makeValidTransfer(String.valueOf(amount), first);

        assertEquals(firstBefore - amount, dashboard.getCardBalance(first));
        assertEquals(secondBefore + amount, dashboard.getCardBalance(second));
    }

    @Test
    void shouldTransferFromSecondToFirst() {
        var first = getFirstCard();
        var second = getSecondCard();
        int firstBefore = dashboard.getCardBalance(first);
        int secondBefore = dashboard.getCardBalance(second);
        int amount = generateValidAmount(secondBefore);

        dashboard = dashboard.selectCardToTransfer(first)
                .makeValidTransfer(String.valueOf(amount), second);

        assertEquals(firstBefore + amount, dashboard.getCardBalance(first));
        assertEquals(secondBefore - amount, dashboard.getCardBalance(second));
    }

    @Test
    void shouldNotTransferMoreThanBalance() {
        var first = getFirstCard();
        var second = getSecondCard();
        int firstBefore = dashboard.getCardBalance(first);
        int amount = generateInvalidAmount(firstBefore);

        var transferPage = dashboard.selectCardToTransfer(second);
        transferPage.makeTransfer(String.valueOf(amount), first);
        transferPage.shouldShowError();
    }
}