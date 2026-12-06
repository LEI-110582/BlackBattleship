package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory8;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Navegação")
public class UserStory8Test extends BaseTest {
    @Test
    @Story("US08 - Navegação entre jogos")
    @DisplayName("US08: Navegar entre Chess e Battleship no menu lateral")
    public void validarNavegacaoMenuLateral() {
        UserStory8 page = new UserStory8();
        page.openBattleshipLobby();
        page.navegarEntreJogos();
        assertTrue(page.noBattleship());
    }
}
