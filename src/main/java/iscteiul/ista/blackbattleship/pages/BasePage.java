package iscteiul.ista.blackbattleship.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.*;

public abstract class BasePage {
    protected static final String BASE_URL = "https://papergames.io/en/battleship";

    @Step("Abrir lobby do Battleship em Papergames.io")
    public void openBattleshipLobby() {
        open(BASE_URL);
        acceptCookiesIfPresent();
    }

    protected void acceptCookiesIfPresent() {
        SelenideElement consentBtn = $x("//button[contains(.,'Agree') or contains(.,'Accept') or contains(.,'Consent')]");
        if (consentBtn.exists()) {
            executeJavaScript("arguments[0].click();", consentBtn);
        }
    }

    protected void jsClick(SelenideElement element) {
        element.should(exist);
        executeJavaScript("arguments[0].click();", element);
    }
}
