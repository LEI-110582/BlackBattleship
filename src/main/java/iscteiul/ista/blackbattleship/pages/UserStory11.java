package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import java.time.Duration;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory11 extends BasePage {
    @Step("Abrir ranking da plataforma")
    public void abrirRanking() {
        open("https://papergames.io/en/battleship/ranking");
        webdriver().shouldHave(urlContaining("/ranking"), Duration.ofSeconds(10));
        $("app-root").shouldBe(visible);
    }

    public boolean estaNoRanking() {
        return url().contains("/ranking");
    }
}
