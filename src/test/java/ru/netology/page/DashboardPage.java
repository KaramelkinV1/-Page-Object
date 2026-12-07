package ru.netology.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.netology.data.DataHelper;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class DashboardPage {
    private static final Pattern BALANCE_PATTERN = Pattern.compile("баланс:\\s*(-?\\d+)");

    private final SelenideElement heading = $("[data-test-id=dashboard]");
    private final ElementsCollection cards = $$(".list__item div");

    public DashboardPage() {
        heading.shouldBe(visible);
    }

    private SelenideElement findCard(DataHelper.CardInfo card) {
        return cards.findBy(text(card.getLast4()));
    }

    public int getCardBalance(DataHelper.CardInfo card) {
        return extractBalance(findCard(card).getText());
    }

    private int extractBalance(String text) {
        Matcher matcher = BALANCE_PATTERN.matcher(text);
        if (!matcher.find()) {
            throw new IllegalStateException("Не найден баланс в тексте: " + text);
        }
        return Integer.parseInt(matcher.group(1));
    }

    public TransferPage selectCardToTransfer(DataHelper.CardInfo card) {
        findCard(card).$("button").click();
        return new TransferPage();
    }
}