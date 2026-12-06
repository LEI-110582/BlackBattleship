package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory2 extends BasePage {
    private final By playFriendBtn = By.xpath("//button[contains(.,'Play with a friend') or contains(.,'friend')]");
    private final By modalOrOverlay = By.cssSelector(".cdk-overlay-pane, app-game-landing, app-root");

    public UserStory2(WebDriver driver) {
        super(driver);
    }

    public void criarSalaAmigo() {
        clickWhenPresent(playFriendBtn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalOrOverlay));
    }

    public boolean salaCriada() {
        return driver.getCurrentUrl().contains("papergames.io");
    }
}
