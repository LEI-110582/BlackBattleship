package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory3 extends BasePage {
    @Step("Aceder à página de classificações do Battleship")
    public void abrirClassificacoes() {
        open("https://papergames.io/en/battleship/ranking");
        $("app-root").shouldBe(visible);
    }

    public boolean estaNasClassificacoes() {
        return url().contains("/ranking");
    }
}
