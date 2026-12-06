package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory12;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory12Test extends BaseTest {

    @Test
    public void testarChangelog() {
        UserStory12 page = new UserStory12(driver);
        page.openBattleshipLobby();
        page.abrirChangelog();
        assertTrue(page.changelogAberto());
    }
}
