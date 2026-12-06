package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import java.time.Duration;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory6 extends BasePage {
    @Step("Aceder à página de criação de torneios")
    public void acederCriarTorneio() {
        jsClick($("a[href*='create-tournament']"));
        webdriver().shouldHave(urlContaining("create-tournament"), Duration.ofSeconds(10));
        $("app-root").shouldBe(visible);
    }

    public boolean paginaTorneioAberta() {
        return url().contains("create-tournament");
    }
}
