package ru.netology.page;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.ElementsCollection;
import ru.netology.data.DataHelper;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class DashboardPage {
    private final SelenideElement heading = $("[data-test-id=dashboard]");
    private final ElementsCollection cards = $$(".list__item div");
    private final String balanceStart = "баланс: ";
    private final String balanceFinish = " р.";

    public DashboardPage() {
        heading.shouldBe(visible); // убеждаемся, что мы на нужной странице
    }

    private SelenideElement findCard(DataHelper.CardInfo card) {
        return cards.findBy(text(card.getLast4()));
    }

    // 1) получить баланс по карте
    public int getCardBalance(DataHelper.CardInfo card) {
        String text = findCard(card).getText();
        return extractBalance(text);
    }

    private int extractBalance(String text) {
        java.util.regex.Matcher m = java.util.regex.Pattern
                .compile("баланс:\\s*(-?\\d+)").matcher(text);
        if (!m.find()) {
            throw new IllegalStateException("Не найден баланс в тексте: " + text);
        }
        return Integer.parseInt(m.group(1));
    }

    public TransferPage selectCardToTransfer(DataHelper.CardInfo card) {
        findCard(card).$("button").click();
        return new TransferPage();
    }
}