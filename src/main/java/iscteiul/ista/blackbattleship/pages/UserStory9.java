package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US09 (Acesso a loja de cosmeticos e avatares).
 */
public class UserStory9 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By gdprAccept = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By shopLink = By.cssSelector("a[href='/en/shop']");

    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Carrega a pagina principal do Battleship e fecha o banner de cookies.
     */
    public void irParaBattleship() {
        driver.get("https://papergames.io/en/battleship");
        try {
            WebElement btn = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(gdprAccept));
            btn.click();
        } catch (Exception ignored) {
        }
    }

    /**
     * Navega para a loja da plataforma.
     */
    public void abrirLoja() {
        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(shopLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        wait.until(ExpectedConditions.urlContains("/shop"));
    }

    /**
     * Indica se o utilizador esta na seccao da loja.
     *
     * @return true se o URL contiver /shop
     */
    public boolean estaNaLoja() {
        return driver.getCurrentUrl().contains("/shop");
    }
}
