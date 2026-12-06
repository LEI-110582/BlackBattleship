package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory1;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory1Test extends BaseTest {
    @Test
    public void validarPartidaContraBot() {
        UserStory1 page = new UserStory1(driver);
        page.openBattleshipLobby();
        page.iniciarContraBot();
        assertTrue(page.jogoIniciado());
    }
}
