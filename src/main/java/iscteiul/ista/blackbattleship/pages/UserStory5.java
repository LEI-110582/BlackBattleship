package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory5 extends BasePage {
    @Step("Iniciar emparelhamento online")
    public void clicarPlayOnline() {
        jsClick($x("//button[contains(.,'Play online') or contains(.,'online')]"));
        $("app-game-landing, .cdk-overlay-pane, app-root").shouldBe(visible);
    }

    public boolean emparelhamentoIniciado() {
        return url().contains("papergames.io");
    }
}
