package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory5;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory5Test extends BaseTest {
    @Test
    public void validarPlayOnline() {
        UserStory5 page = new UserStory5(driver);
        page.openBattleshipLobby();
        page.clicarPlayOnline();
        assertTrue(page.emparelhamentoIniciado());
    }
}
