package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class UserStory11 extends BasePage {
    private final By rankaLink = By.cssSelector("a[href='/en/blog/ranka']");
    private final By articleContent = By.cssSelector("article, h1, main");

    public UserStory11(WebDriver driver) {
        super(driver);
    }

    public void abrirPaginaRanka() {
        clickWhenPresent(rankaLink);
        wait.until(ExpectedConditions.urlContains("/blog/ranka"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(articleContent));
    }

    public boolean paginaRankaAberta() {
        return driver.getCurrentUrl().contains("/blog/ranka");
    }
}
