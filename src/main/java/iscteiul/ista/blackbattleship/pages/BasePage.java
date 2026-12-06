package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected static final String BASE_URL = "https://papergames.io/en/battleship";
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By consentButton = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openBattleshipLobby() {
        driver.get(BASE_URL);
        dismissConsentIfPresent();
    }

    protected void dismissConsentIfPresent() {
        try {
            WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(consentButton));
            btn.click();
        } catch (Exception ignored) {
        }
    }

    protected void clickWhenPresent(By locator) {
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }
}
