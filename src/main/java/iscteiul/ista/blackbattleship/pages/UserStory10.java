package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory10 extends BasePage {
    private final By connect4Link = By.cssSelector("a[href='/en/connect4']");
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory10(WebDriver driver) {
        super(driver);
    }

    public void abrirConnect4() {
        clickWhenPresent(connect4Link);
        wait.until(ExpectedConditions.urlContains("/connect4"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean estaNoConnect4() {
        return driver.getCurrentUrl().contains("/connect4");
    }
}
