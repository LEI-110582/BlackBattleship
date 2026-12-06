package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory2 extends BasePage {
    @Step("Criar sala para jogar com um amigo")
    public void criarSalaAmigo() {
        jsClick($x("//button[contains(.,'Play with a friend') or contains(.,'friend')]"));
        $(".cdk-overlay-pane, app-game-landing, app-root").shouldBe(visible);
    }

    public boolean salaCriada() {
        return url().contains("papergames.io");
    }
}
