package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory9;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Comunidade e Loja")
public class UserStory9Test extends BaseTest {
    @Test
    @Story("US09 - Loja da plataforma")
    @DisplayName("US09: Aceder à loja da plataforma")
    public void testarAcessoLoja() {
        UserStory9 page = new UserStory9();
        page.openBattleshipLobby();
        page.abrirLoja();
        assertTrue(page.estaNaLoja());
    }
}
