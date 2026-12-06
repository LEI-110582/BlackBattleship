package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory6 extends BasePage {
    private final By createTournamentLink = By.cssSelector("a[href*='create-tournament']");
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory6(WebDriver driver) {
        super(driver);
    }

    public void acederCriarTorneio() {
        clickWhenPresent(createTournamentLink);
        wait.until(ExpectedConditions.urlContains("create-tournament"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean paginaTorneioAberta() {
        return driver.getCurrentUrl().contains("create-tournament");
    }
}
