package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Modos de Jogo")
public class UserStory5Test extends BaseTest {
    @Test
    @Story("US05 - Emparelhamento online")
    @DisplayName("US05: Iniciar partida online")
    public void validarPlayOnline() {
        UserStory5 page = new UserStory5();
        page.openBattleshipLobby();
        page.clicarPlayOnline();
        assertTrue(page.emparelhamentoIniciado());
    }
}
