package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory9 extends BasePage {
    private final By shopLink = By.cssSelector("a[href='/en/shop']");
    private final By shopContainer = By.cssSelector("app-shop, main, .container");

    public UserStory9(WebDriver driver) {
        super(driver);
    }

    public void abrirLoja() {
        clickWhenPresent(shopLink);
        wait.until(ExpectedConditions.urlContains("/shop"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(shopContainer));
    }

    public boolean estaNaLoja() {
        return driver.getCurrentUrl().contains("/shop");
    }
}
