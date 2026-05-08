package ru.netology.web.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class DashboardPage {

    private ElementsCollection cards = $$(".list__item div");
    private final String balanceStart = "баланс: ";
    private final String balanceFinish = " р.";
    private SelenideElement heading = $("[data-test-id=dashboard]");
    private SelenideElement reloadButton = $("[data-test-id= 'action-reload']");


    public DashboardPage() {
        heading.shouldBe(visible);
    }


    private SelenideElement getCard(DataHelper.cardInfo cardInfo){
        return cards.find(Condition.attribute("data-test-id", cardInfo.getTestId()));
    }

    public int getCardBalance(DataHelper.cardInfo cardInfo){
        String text = getCard(cardInfo).text();
        return extractBalance(text);
    }

    public TransferPage selectCard (DataHelper.cardInfo cardInfo){
        getCard(cardInfo).$("button").click();
        return new TransferPage();
    }


    public void reloadDashboardPage(){
        reloadButton.click();
        heading.shouldBe(visible);
    }


    private int extractBalance(String text) {
        var start = text.indexOf(balanceStart);
        var finish = text.indexOf(balanceFinish);
        var value = text.substring(start + balanceStart.length(), finish);
        return Integer.parseInt(value);
    }


    public void checkBalance(DataHelper.cardInfo cardInfo, int expectedBalance) {
        getCard(cardInfo).shouldBe(visible).should(text(balanceStart + expectedBalance + balanceFinish));
    }
}
