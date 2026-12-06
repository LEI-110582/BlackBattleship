package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory1 extends BasePage {
    private final By playVsRobotBtn = By.xpath("//button[contains(.,'Play vs robot') or contains(.,'robot')]");
    private final By gameArea = By.cssSelector("app-game-landing, .cdk-overlay-pane, app-root");

    public UserStory1(WebDriver driver) {
        super(driver);
    }

    public void iniciarContraBot() {
        clickWhenPresent(playVsRobotBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(gameArea));
    }

    public boolean jogoIniciado() {
        return driver.getCurrentUrl().contains("papergames.io");
    }
}
