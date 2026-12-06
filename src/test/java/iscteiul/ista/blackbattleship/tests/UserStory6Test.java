package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory6;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Torneios")
public class UserStory6Test extends BaseTest {
    @Test
    @Story("US06 - Criação de torneios")
    @DisplayName("US06: Aceder à página de criação de torneios")
    public void validarAcessoCriarTorneio() {
        UserStory6 page = new UserStory6();
        page.openBattleshipLobby();
        page.acederCriarTorneio();
        assertTrue(page.paginaTorneioAberta());
    }
}
