package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory8 extends BasePage {
    private final By chessNav = By.cssSelector("a[href='/en/chess']");
    private final By battleshipNav = By.cssSelector("a[href='/en/battleship']");

    public UserStory8(WebDriver driver) {
        super(driver);
    }

    public void navegarEntreJogos() {
        clickWhenPresent(chessNav);
        wait.until(ExpectedConditions.urlContains("/chess"));
        clickWhenPresent(battleshipNav);
        wait.until(ExpectedConditions.urlContains("/battleship"));
    }

    public boolean noBattleship() {
        return driver.getCurrentUrl().contains("/battleship");
    }
}
