package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory5 extends BasePage {
    private final By playOnlineBtn = By.xpath("//button[contains(.,'Play online') or contains(.,'online')]");
    private final By matchArea = By.cssSelector("app-game-landing, .cdk-overlay-pane, app-root");

    public UserStory5(WebDriver driver) {
        super(driver);
    }

    public void clicarPlayOnline() {
        clickWhenPresent(playOnlineBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(matchArea));
    }

    public boolean emparelhamentoIniciado() {
        return driver.getCurrentUrl().contains("papergames.io");
    }
}
