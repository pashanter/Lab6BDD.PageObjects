package ru.netology.web.page;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.By;
import ru.netology.web.data.DataHelper;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {

    SelenideElement codeVerification = $("[data-test-id = 'code'] input");
    SelenideElement buttonVerification = $("[data-test-id = 'action-verify']");

    public VerificationPage() {
        codeVerification.shouldBe(visible);
    }

    public DashboardPage validCode(DataHelper.VerificationCode verificationCode) {
        codeVerification.setValue(verificationCode.getCode());
        buttonVerification.click();
        return new DashboardPage();
    }
}
