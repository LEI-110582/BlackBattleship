package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory2;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Modos de Jogo")
public class UserStory2Test extends BaseTest {
    @Test
    @Story("US02 - Partida privada com amigo")
    @DisplayName("US02: Criar sala privada para amigo")
    public void validarPartidaComAmigo() {
        UserStory2 page = new UserStory2();
        page.openBattleshipLobby();
        page.criarSalaAmigo();
        assertTrue(page.salaCriada());
    }
}
