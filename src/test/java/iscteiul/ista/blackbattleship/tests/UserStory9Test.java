package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory9;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory9Test extends BaseTest {

    @Test
    public void testarAcessoLoja() {
        UserStory9 page = new UserStory9(driver);
        page.openBattleshipLobby();
        page.abrirLoja();
        assertTrue(page.estaNaLoja());
    }
}
