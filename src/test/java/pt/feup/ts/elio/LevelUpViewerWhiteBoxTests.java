package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.Menu;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.LevelUpChoice;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.HeroFactory;
import pt.feup.ts.elio.view.LevelUpViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class LevelUpViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "WARRIOR, HP, COMMON, 1, 10, #808080, 10, 'Increase HP by 20%'",
            "WARRIOR, DAMAGE, COMMON, 1, 9, #808080, 10, 'Increase Damage by 20%'",
            "WARRIOR, SHIELD, COMMON, 1, 9, #808080, 10, 'Increase Shield by +20'",
            "WARRIOR, XP, COMMON, 1, 8, #808080, 10, 'Increase XP Gain by 20%'",
            "GUNMAN, CLASS_SPECIFIC_1, COMMON, 1, 10, #808080, 10, 'Increase Ammo by 20%'",
            "WARRIOR, CLASS_SPECIFIC_1, COMMON, 1, 7, #808080, 10, 'Increase Lifesteal by 20%'",
            "MAGE, CLASS_SPECIFIC_1, COMMON, 1, 10, #808080, 10, 'Increase Mana by 20%'",
            "GUNMAN, CLASS_SPECIFIC_2, COMMON, 1, 6, #808080, 10, 'Increase Reload Speed by 20%'",
            "WARRIOR, CLASS_SPECIFIC_2, COMMON, 1, 8, #808080, 10, 'Increase Hardness by 20%'",
            "MAGE, CLASS_SPECIFIC_2, COMMON, 1, 7, #808080, 10, 'Increase Mana Regen by 20%'",
            "WARRIOR, HP, COMMON, 2, 38, #808080, 38, 'Increase HP by 20%'",
            "MAGE, SHIELD, COMMON, 3, 65, #808080, 66, 'Increase Shield by +20'",
            "WARRIOR, HP, UNCOMMON, 2, 39, #3CAE63, 38, 'Increase HP by 30%'",
            "MAGE, SHIELD, UNCOMMON, 3, 66, #3CAE63, 66, 'Increase Shield by +30'",
            "WARRIOR, HP, RARE, 2, 38, #6E00B3, 38, 'Increase HP by 50%'",
            "MAGE, SHIELD, RARE, 3, 64, #6E00B3, 66, 'Increase Shield by +50'",
            "WARRIOR, HP, LEGENDARY, 2, 39, #EFBF04, 38, 'Increase HP by 100%'",
            "MAGE, SHIELD, LEGENDARY, 3, 66, #EFBF04, 66, 'Increase Shield by +100'"
    })
    void describesEachUpgrade(Hero.HeroType hero, LevelUpChoice.LevelUpType type, LevelUpChoice.Rarity rarity,
            int number, int textX, String color, int titleX, String text) throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        Arena arena = new Arena(100, 25, HeroFactory.createHero(hero, 40, 10));
        List<LevelUpChoice> options = List.of(new LevelUpChoice(number, rarity, type));
        new LevelUpViewer(menu, arena, options).draw(gui);
        String title = rarity + " -> Press \"" + number + "\"";
        verify(gui).drawText(new Position(titleX, 13), title, color, true);
        verify(gui).drawText(new Position(textX, 14), text, "#FFFFFF", false);
    }

    @Test
    void drawsTheHeader() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        new LevelUpViewer(menu, null, List.of()).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(46, 5), "Congrats!", "#FFFFFF", true);
        verify(gui).drawText(new Position(43, 6), "You LEVELED Up!", "#FFFFFF", false);
        verify(gui).drawText(new Position(42, 10), "Choose Wisely...", "#FFFFFF", false);
        verifyNoMoreInteractions(gui);
    }
}
