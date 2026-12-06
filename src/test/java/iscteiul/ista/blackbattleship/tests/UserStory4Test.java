package iscteiul.ista.blackbattleship.tests;

import io.qameta.allure.*;
import iscteiul.ista.blackbattleship.pages.UserStory4;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("BlackBattleship - Papergames.io")
@Feature("Interface e Internacionalização")
public class UserStory4Test extends BaseTest {
    @Test
    @Story("US04 - Seletor de idioma")
    @DisplayName("US04: Validar disponibilidade do seletor de idioma")
    public void validarIdiomaDisponivel() {
        UserStory4 page = new UserStory4();
        page.openBattleshipLobby();
        assertTrue(page.seletorIdiomaVisivel());
    }
}
