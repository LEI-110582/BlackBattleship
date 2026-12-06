package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US04 (Inicio de partida contra o computador/robot).
 */
public class UserStory4 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playRobotButton = By.xpath("//button[contains(.,'Play vs robot') or contains(.,'robot')]");
    private final By landingContainer = By.cssSelector("app-game-landing");

    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Abre a pagina do jogo.
     */
    public void abrirPagina() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Clica na opcao de jogar contra o robot.
     */
    public void iniciarContraRobot() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(playRobotButton));
        btn.click();
    }

    /**
     * Confirma que o componente de jogo esta carregado.
     *
     * @return true se o URL corresponder ao Battleship
     */
    public boolean jogoCarregado() {
        wait.until(ExpectedConditions.presenceOfElementLocated(landingContainer));
        return driver.getCurrentUrl().contains("battleship");
    }
}
