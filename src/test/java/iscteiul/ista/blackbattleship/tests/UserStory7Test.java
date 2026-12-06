package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory7;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

@Epic("BlackBattleship - Papergames.io")
@Feature("Documentação e Regras")
public class UserStory7Test extends BaseTest {
    @Test
    @Story("US07 - Guia de regras")
    @DisplayName("US07: Validar acesso aos guias de regras")
    public void validarGuiaRegras() {
        UserStory7 page = new UserStory7();
        page.openBattleshipLobby();
        String href = page.obterLinkRegras();
        assertNotNull(href);
        assertTrue(href.contains("game-guides"));
    }
}
