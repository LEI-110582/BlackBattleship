package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory12 extends BasePage {
    @Step("Abrir página de changelog e atualizações")
    public void abrirChangelog() {
        jsClick($("a[href*='changelog']"));
        $("app-root").shouldBe(visible);
    }

    public boolean estaNoChangelog() {
        return url().contains("changelog");
    }
}
