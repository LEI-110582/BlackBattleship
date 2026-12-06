package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Selenide.$;

public class UserStory7 extends BasePage {
    @Step("Obter hiperligação para os guias de regras")
    public String obterLinkRegras() {
        return $("a[href*='game-guides']").should(exist).getAttribute("href");
    }
}
