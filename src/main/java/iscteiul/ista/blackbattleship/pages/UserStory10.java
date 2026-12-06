package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory10 extends BasePage {
    private final By tournamentsLink = By.cssSelector("a[href*='tournaments']");
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory10(WebDriver driver) {
        super(driver);
    }

    public void abrirTorneios() {
        clickWhenPresent(tournamentsLink);
        wait.until(ExpectedConditions.urlContains("tournament"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean estaNosTorneios() {
        return driver.getCurrentUrl().contains("tournament");
    }
}
