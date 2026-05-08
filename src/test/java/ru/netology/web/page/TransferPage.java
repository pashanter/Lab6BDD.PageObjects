package ru.netology.web.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class TransferPage {

    private final  SelenideElement transferButton = $("[data-test-id= 'action-transfer']");
    private final SelenideElement checkTransferPage = $(byText("Пополнение карты"));
    private final SelenideElement sumAmount = $("[data-test-id= 'amount'] input");
    private final SelenideElement fromCard = $("[data-test-id= 'from'] input");
    private final SelenideElement errorinMessage = $("[data-test-id= 'error-notification']");



    public TransferPage() {
        checkTransferPage.shouldBe(visible);
    }

    public void BeginTransfer(String amoutToTransfer, DataHelper.cardInfo cardInfo) {
        sumAmount.setValue(amoutToTransfer);
        fromCard.setValue(cardInfo.getNumber());
        transferButton.click();
    }


    public DashboardPage toDoTransfer(String amoutToTransfer, DataHelper.cardInfo cardInfo) {
        BeginTransfer(amoutToTransfer, cardInfo);
        return new DashboardPage();
    }

    public void ErrorMessage(String teextError) {
        errorinMessage
                .should(Condition.text(teextError))
                .should(Condition.visible, Duration.ofSeconds(15));
//                .should(Condition.text(teextError));

    }


}
