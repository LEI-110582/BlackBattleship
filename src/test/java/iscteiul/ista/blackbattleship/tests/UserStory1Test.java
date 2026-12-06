package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory1;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Modos de Jogo")
public class UserStory1Test extends BaseTest {
    @Test
    @Story("US01 - Partida contra o robô")
    @DisplayName("US01: Iniciar partida contra o robô")
    public void validarPartidaContraBot() {
        UserStory1 page = new UserStory1();
        page.openBattleshipLobby();
        page.iniciarContraBot();
        assertTrue(page.jogoIniciado());
    }
}
