package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object para a US01 (Definicao de Nickname e Perfil antes da partida).
 */
public class UserStory1 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By consentButton = By.cssSelector("button.fc-cta-consent, button[aria-label='Consent']");
    private final By playVsRobotBtn = By.xpath("//button[contains(.,'Play vs robot') or contains(.,'robot')]");
    private final By nicknameInputs = By.cssSelector("input[type='text'], input[placeholder]");

    public UserStory1(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navega para a pagina do jogo Battleship e fecha o aviso de privacidade se existir.
     */
    public void abrirPagina() {
        driver.get("https://papergames.io/en/battleship");
        try {
            WebElement consent = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(consentButton));
            consent.click();
        } catch (Exception ignored) {
        }
    }

    /**
     * Abre o dialogo de preparacao de jogo onde o nickname pode ser preenchido.
     */
    public void abrirDialogoJogador() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    /**
     * Preenche o campo de nickname caso esteja visivel no dialogo.
     *
     * @param nickname nome a atribuir ao jogador
     * @return texto efetivamente presente no campo ou titulo da pagina
     */
    public String definirNickname(String nickname) {
        List<WebElement> inputs = driver.findElements(nicknameInputs);
        for (WebElement input : inputs) {
            if (input.isDisplayed() && input.isEnabled()) {
                input.clear();
                input.sendKeys(nickname);
                return input.getAttribute("value");
            }
        }
        return driver.getTitle();
    }
}
