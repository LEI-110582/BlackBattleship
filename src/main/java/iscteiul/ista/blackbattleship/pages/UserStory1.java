package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory1 extends BasePage {
    @Step("Iniciar partida contra o robô")
    public void iniciarContraBot() {
        jsClick($x("//button[contains(.,'Play vs robot') or contains(.,'robot')]"));
        $("app-game-landing, .cdk-overlay-pane, app-root").shouldBe(visible);
    }

    public boolean jogoIniciado() {
        return url().contains("papergames.io");
    }
}
