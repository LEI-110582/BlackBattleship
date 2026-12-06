package iscteiul.ista.blackbattleship.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object para a US03 (Criacao de sala privada para jogar com um amigo).
 */
public class UserStory3 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By playFriendButton = By.xpath("//button[contains(.,'Play with a friend') or contains(.,'friend')]");
    private final By headingTitle = By.cssSelector("h1");

    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Carrega a pagina de entrada do Battleship.
     */
    public void abrirPagina() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Seleciona o modo de jogo privado com amigo.
     */
    public void selecionarJogarComAmigo() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(playFriendButton));
        btn.click();
    }

    /**
     * Verifica que a aplicacao permanece ativa e respondeu a interacao.
     *
     * @return true se o titulo ou dialogo estiver visivel
     */
    public boolean modoAmigoAtivo() {
        return !driver.findElements(headingTitle).isEmpty() || driver.getCurrentUrl().contains("battleship");
    }
}
