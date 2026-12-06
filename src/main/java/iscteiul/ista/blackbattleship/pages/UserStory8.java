package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.WebDriverRunner.url;

public class UserStory8 extends BasePage {
    @Step("Alternar entre jogos no menu lateral")
    public void navegarEntreJogos() {
        jsClick($("a[href='/en/chess']"));
        jsClick($("a[href='/en/battleship']"));
    }

    public boolean noBattleship() {
        return url().contains("/battleship");
    }
}
