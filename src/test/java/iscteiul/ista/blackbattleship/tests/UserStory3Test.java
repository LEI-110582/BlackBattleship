package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory3;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Classificações e Estatísticas")
public class UserStory3Test extends BaseTest {
    @Test
    @Story("US03 - Classificações do Battleship")
    @DisplayName("US03: Consultar classificações do Battleship")
    public void validarAcessoClassificacoes() {
        UserStory3 page = new UserStory3();
        page.openBattleshipLobby();
        page.abrirClassificacoes();
        assertTrue(page.estaNasClassificacoes());
    }
}
