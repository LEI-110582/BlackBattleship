package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import java.time.Duration;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory9 extends BasePage {
    @Step("Aceder à loja da plataforma")
    public void abrirLoja() {
        jsClick($("a[href*='/shop']"));
        webdriver().shouldHave(urlContaining("/shop"), Duration.ofSeconds(10));
        $("app-root").shouldBe(visible);
    }

    public boolean estaNaLoja() {
        return url().contains("/shop");
    }
}
