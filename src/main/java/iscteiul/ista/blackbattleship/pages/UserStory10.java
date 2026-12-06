package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory10 extends BasePage {
    private final By myTournamentsLink = By.cssSelector("a[href='/en/t/my-tournaments']");
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory10(WebDriver driver) {
        super(driver);
    }

    public void abrirMeusTorneios() {
        clickWhenPresent(myTournamentsLink);
        wait.until(ExpectedConditions.urlContains("my-tournaments"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean estaNosMeusTorneios() {
        return driver.getCurrentUrl().contains("my-tournaments");
    }
}
