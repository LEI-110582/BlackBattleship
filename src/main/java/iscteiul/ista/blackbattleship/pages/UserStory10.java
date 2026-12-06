package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory10 extends BasePage {
    @Step("Navegar para o modo Connect 4 a partir do lobby")
    public void abrirConnect4() {
        jsClick($("a[href='/en/connect4']"));
        $("app-root").shouldBe(visible);
    }

    public boolean estaNoConnect4() {
        return url().contains("/connect4");
    }
}
