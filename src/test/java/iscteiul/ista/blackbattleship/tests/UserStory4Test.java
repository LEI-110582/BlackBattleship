package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory4Test extends BaseTest {
    @Test
    public void validarIdiomaDisponivel() {
        UserStory4 page = new UserStory4(driver);
        page.openBattleshipLobby();
        assertTrue(page.seletorIdiomaVisivel());
    }
}
