package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory3 extends BasePage {
    private final By pageRoot = By.cssSelector("app-root");

    public UserStory3(WebDriver driver) {
        super(driver);
    }

    public void abrirClassificacoes() {
        driver.get("https://papergames.io/en/battleship/ranking");
        wait.until(ExpectedConditions.urlContains("/ranking"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageRoot));
    }

    public boolean estaNasClassificacoes() {
        return driver.getCurrentUrl().contains("/ranking");
    }
}
