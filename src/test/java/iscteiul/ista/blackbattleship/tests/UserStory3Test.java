package iscteiul.ista.blackbattleship.tests;

import iscteiul.ista.blackbattleship.pages.UserStory3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserStory3Test extends BaseTest {
    @Test
    public void validarAcessoClassificacoes() {
        UserStory3 page = new UserStory3(driver);
        page.openBattleshipLobby();
        page.abrirClassificacoes();
        assertTrue(page.estaNasClassificacoes());
    }
}
