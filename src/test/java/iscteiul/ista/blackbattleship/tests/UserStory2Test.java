package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory2;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory2Test extends BaseTest {
    @Test
    public void validarPartidaComAmigo() {
        UserStory2 page = new UserStory2(driver);
        page.openBattleshipLobby();
        page.criarSalaAmigo();
        assertTrue(page.salaCriada());
    }
}
