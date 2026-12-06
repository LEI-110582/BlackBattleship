package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory10 extends BasePage {
    private final By rulesLink = By.cssSelector("a[href='/en/battleship/rules'], a[href*='battleship/rules']");
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory10(WebDriver driver) {
        super(driver);
    }

    public void abrirRegrasBattleship() {
        clickWhenPresent(rulesLink);
        wait.until(ExpectedConditions.urlContains("rules"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean estaNasRegras() {
        return driver.getCurrentUrl().contains("rules");
    }
}
