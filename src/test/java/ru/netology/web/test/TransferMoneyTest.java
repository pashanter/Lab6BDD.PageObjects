package ru.netology.web.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.web.data.DataHelper;
import ru.netology.web.page.DashboardPage;
import ru.netology.web.page.LoginPage;
import ru.netology.web.page.TransferPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static ru.netology.web.data.DataHelper.*;

public class TransferMoneyTest {

    int firstBalance;
    int secondBalance;
    DashboardPage dashboardPage;
    cardInfo firstCard;
    cardInfo secondCard;



    @BeforeEach
    void setUp()
    {
        var open = open("http://localhost:9999", LoginPage.class);
        var authInfo = DataHelper.getAuthInfo();
        var verificationPage = open.validLogin(authInfo);
        var verificationCode = DataHelper.getVerificationCode();
        dashboardPage = verificationPage.validCode(verificationCode);
        firstCard = getFirstCardInfo();
        secondCard = getSecondCardInfo();
        firstBalance = dashboardPage.getCardBalance(firstCard);
        secondBalance = dashboardPage.getCardBalance(secondCard);
    }


    @Test

    void testTransferMoneyFirstToSecondCard()
    {
        var amount = generateValidAmount(firstBalance);
        var expectedBalanceFirstCard = firstBalance -  amount;
        var expectedBalanceSecondCard = secondBalance + amount;
        var transferPage = dashboardPage.selectCard(secondCard);
        dashboardPage = transferPage.toDoTransfer(String.valueOf(amount), firstCard);
//        var actualBalanceFirstCard = dashboardPage.getCardBalance(firstCard);
//        var actualBalanceSecondCard = dashboardPage.getCardBalance(secondCard);

        dashboardPage.checkBalance(firstCard, expectedBalanceFirstCard);
        dashboardPage.checkBalance(secondCard, expectedBalanceSecondCard);

//        assertEquals(expectedBalanceFirstCard, actualBalanceFirstCard);
//        assertEquals(expectedBalanceSecondCard, actualBalanceSecondCard);

    }



//    @Test
//    void testTransferMoneySecondToFirstCard()
//    {
//        var amount = generateValidAmount(secondBalance);
//        var expectedBalanceSecondCard = secondBalance -  amount;
//        var expectedBalanceFirstCard = firstBalance + amount;
//        var transferPage = dashboardPage.selectCard(firstCard);
//        dashboardPage = transferPage.toDoTransfer(String.valueOf(amount), secondCard);
//        var actualBalanceSecondCard = dashboardPage.getCardBalance(secondCard);
//        var actualBalanceFirstCard = dashboardPage.getCardBalance(firstCard);
//        assertEquals(expectedBalanceFirstCard, actualBalanceFirstCard);
//        assertEquals(expectedBalanceSecondCard, actualBalanceSecondCard);
//    }


    @Test
    void TransferMoneyForCatchErrorMessage()
    {
        var amount = generateInvalidAmount(secondBalance);
        var transferPage = dashboardPage.selectCard(firstCard);
        dashboardPage = transferPage.toDoTransfer(String.valueOf(amount), secondCard);

        transferPage.ErrorMessage("Ошибка");
        dashboardPage.reloadDashboardPage();
        dashboardPage.checkBalance(firstCard, firstBalance);
        dashboardPage.checkBalance(secondCard, secondBalance);




//        assertEquals(firstBalance, actualBalanceFirstCard);
//        assertEquals(secondBalance, actualBalanceSecondCard);
    }
}
