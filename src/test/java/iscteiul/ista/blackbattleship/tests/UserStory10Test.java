package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory10;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory10Test extends BaseTest {

    @Test
    public void testarRegrasBattleship() {
        UserStory10 page = new UserStory10(driver);
        page.openBattleshipLobby();
        page.abrirRegrasBattleship();
        assertTrue(page.estaNasRegras());
    }
}
