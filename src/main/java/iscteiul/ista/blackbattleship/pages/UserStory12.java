package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory12 extends BasePage {
    private final By changelogLink = By.cssSelector("a[href='/en/changelog']");
    private final By changelogBody = By.cssSelector("main, .container, app-root");

    public UserStory12(WebDriver driver) {
        super(driver);
    }

    public void abrirChangelog() {
        clickWhenPresent(changelogLink);
        wait.until(ExpectedConditions.urlContains("/changelog"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(changelogBody));
    }

    public boolean changelogAberto() {
        return driver.getCurrentUrl().contains("/changelog");
    }
}
