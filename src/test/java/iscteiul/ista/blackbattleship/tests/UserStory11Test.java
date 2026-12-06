package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory11;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Classificações e Estatísticas")
public class UserStory11Test extends BaseTest {
    @Test
    @Story("US11 - Ranking global")
    @DisplayName("US11: Consultar ranking global da plataforma")
    public void testarSistemaRanking() {
        UserStory11 page = new UserStory11();
        page.openBattleshipLobby();
        page.abrirRanking();
        assertTrue(page.estaNoRanking());
    }
}
