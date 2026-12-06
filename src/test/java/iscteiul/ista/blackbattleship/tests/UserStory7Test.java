package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory7;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory7Test extends BaseTest {
    @Test
    public void validarGuiaRegras() {
        UserStory7 page = new UserStory7(driver);
        page.openBattleshipLobby();
        String href = page.obterLinkRegras();
        assertNotNull(href);
        assertTrue(href.contains("game-guides"));
    }
}
