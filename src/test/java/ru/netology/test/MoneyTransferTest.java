package ru.netology.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.netology.data.DataHelper.*;
import static ru.netology.data.DataHelper.CardInfo.*;
import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Disabled;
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


    @Disabled("Баг: возможен перевод суммы больше баланса, см. Issue #1")
    @Test
    void shouldNotTransferMoreThanBalance() {
        var first = getFirstCard();
        var second = getSecondCard();
        int firstBefore = dashboard.getCardBalance(first);
        int secondBefore = dashboard.getCardBalance(second);
        int amount = generateInvalidAmount(firstBefore);

        var transferPage = dashboard.selectCardToTransfer(second);
        transferPage.makeTransfer(String.valueOf(amount), first);
        transferPage.shouldShowError();

        dashboard = new DashboardPage();
        assertEquals(firstBefore, dashboard.getCardBalance(first));
        assertEquals(secondBefore, dashboard.getCardBalance(second));
    }
    @BeforeAll
    static void setUpAll() {
        ChromeOptions options = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--incognito");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        if (System.getenv("CI") != null) {
            options.addArguments("--headless=new");
        }
        Configuration.browserCapabilities = options;
    }
}