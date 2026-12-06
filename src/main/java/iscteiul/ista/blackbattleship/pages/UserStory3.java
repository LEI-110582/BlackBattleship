package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory3 extends BasePage {
    private final By leaderboardLink = By.cssSelector("a[href*='leaderboard']");
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory3(WebDriver driver) {
        super(driver);
    }

    public void abrirClassificacoes() {
        clickWhenPresent(leaderboardLink);
        wait.until(ExpectedConditions.urlContains("leaderboard"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean estaNasClassificacoes() {
        return driver.getCurrentUrl().contains("leaderboard");
    }
}
