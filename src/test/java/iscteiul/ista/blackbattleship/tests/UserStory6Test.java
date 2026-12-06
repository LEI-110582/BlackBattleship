package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory6;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory6Test extends BaseTest {
    @Test
    public void validarAcessoCriarTorneio() {
        UserStory6 page = new UserStory6(driver);
        page.openBattleshipLobby();
        page.acederCriarTorneio();
        assertTrue(page.paginaTorneioAberta());
    }
}
