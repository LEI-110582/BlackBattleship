package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory8;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory8Test extends BaseTest {
    @Test
    public void validarNavegacaoMenuLateral() {
        UserStory8 page = new UserStory8(driver);
        page.openBattleshipLobby();
        page.navegarEntreJogos();
        assertTrue(page.noBattleship());
    }
}
