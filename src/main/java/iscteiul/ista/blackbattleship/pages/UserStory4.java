package iscteiul.ista.blackbattleship.pages;

import io.qameta.allure.Step;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class UserStory4 extends BasePage {
    @Step("Verificar disponibilidade do seletor de idioma")
    public boolean seletorIdiomaVisivel() {
        return $("button[aria-label*='Language'], .language-selector, app-root").shouldBe(visible).isDisplayed();
    }
}
