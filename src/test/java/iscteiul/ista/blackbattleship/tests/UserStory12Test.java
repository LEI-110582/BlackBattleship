package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory12;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Documentação e Regras")
public class UserStory12Test extends BaseTest {
    @Test
    @Story("US12 - Changelog e novidades")
    @DisplayName("US12: Consultar changelog de atualizações")
    public void testarConsultaChangelog() {
        UserStory12 page = new UserStory12();
        page.openBattleshipLobby();
        page.abrirChangelog();
        assertTrue(page.estaNoChangelog());
    }
}
