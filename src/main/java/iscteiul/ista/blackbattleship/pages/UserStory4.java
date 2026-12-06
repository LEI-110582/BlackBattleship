package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory4 extends BasePage {
    private final By languageTrigger = By.cssSelector("button[aria-label*='Language'], .language-selector, app-root");

    public UserStory4(WebDriver driver) {
        super(driver);
    }

    public boolean seletorIdiomaVisivel() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(languageTrigger)).isDisplayed();
    }
}
