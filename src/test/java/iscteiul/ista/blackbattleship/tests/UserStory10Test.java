package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory10;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Navegação")
public class UserStory10Test extends BaseTest {
    @Test
    @Story("US10 - Alternar modo de jogo")
    @DisplayName("US10: Navegar para Connect 4 a partir do lobby")
    public void testarAlternarParaConnect4() {
        UserStory10 page = new UserStory10();
        page.openBattleshipLobby();
        page.abrirConnect4();
        assertTrue(page.estaNoConnect4());
    }
}
