package ru.netology.page;

import com.codeborne.selenide.SelenideElement;
import ru.netology.data.DataHelper;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class TransferPage {
    private final SelenideElement amountField = $("[data-test-id=amount] input");
    private final SelenideElement fromField = $("[data-test-id=from] input");
    private final SelenideElement transferButton = $("[data-test-id=action-transfer]");
    private final SelenideElement errorNotification = $("[data-test-id=error-notification]");

    public TransferPage() {
        amountField.shouldBe(visible);
    }

    public DashboardPage makeValidTransfer(String amount, DataHelper.CardInfo from) {
        makeTransfer(amount, from);
        return new DashboardPage();
    }

    public void makeTransfer(String amount, DataHelper.CardInfo from) {
        amountField.setValue(amount);
        fromField.setValue(from.getCardNumber());
        transferButton.click();
    }

    public void shouldShowError() {
        errorNotification.shouldBe(visible).shouldHave(text("Ошибка"));
    }
}