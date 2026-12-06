package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory11;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory11Test extends BaseTest {

    @Test
    public void testarPaginaRanking() {
        UserStory11 page = new UserStory11(driver);
        page.openBattleshipLobby();
        page.abrirPaginaRanka();
        assertTrue(page.paginaRankaAberta());
    }
}
