package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory7 extends BasePage {
    private final By guideLink = By.cssSelector("a[href*='game-guides']");

    public UserStory7(WebDriver driver) {
        super(driver);
    }

    public String obterLinkRegras() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(guideLink)).getAttribute("href");
    }
}
