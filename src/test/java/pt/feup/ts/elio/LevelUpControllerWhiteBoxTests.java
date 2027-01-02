package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import org.mockito.ArgumentCaptor;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.controller.LevelUpController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.LevelUpChoice;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Mage;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.state.LevelUpState;
import pt.feup.ts.elio.state.State;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LevelUpControllerWhiteBoxTests {

    private static Arena choose(Hero hero, LevelUpChoice.Rarity rarity, LevelUpChoice.LevelUpType type) throws IOException {
        Arena arena = new Arena(100, 25, hero);
        List<LevelUpChoice> options = List.of(new LevelUpChoice(1, rarity, type));
        LevelUpController controller = new LevelUpController(new Menu("#000000", "#FFFFFF", 100, 25), arena, options, 1);
        controller.processKey(mock(Game.class), new KeyStroke('1', false, false));
        return arena;
    }

    @ParameterizedTest
    @CsvSource({
            "COMMON, 60",
            "UNCOMMON, 65",
            "RARE, 75",
            "LEGENDARY, 100"
    })
    void rarityScalesDamage(LevelUpChoice.Rarity rarity, int damage) throws IOException {
        Warrior hero = new Warrior(40, 10);
        choose(hero, rarity, LevelUpChoice.LevelUpType.DAMAGE);
        assertEquals(damage, hero.getDamage(), "damage");
    }

    @Test
    void healthUpgradeRaisesMaximumAndCurrent() throws IOException {
        Warrior hero = new Warrior(40, 10);
        hero.setHP(100);
        choose(hero, LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.HP);
        assertEquals(144, hero.getMaxHP(), "max hp");
        assertEquals(124, hero.getHP(), "hp");
    }

    @Test
    void shieldUpgradeAddsShield() throws IOException {
        Warrior hero = new Warrior(40, 10);
        choose(hero, LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.SHIELD);
        assertEquals(20, hero.getMaxShield(), "max shield");
        assertEquals(20, hero.getShield(), "shield");
    }

    @Test
    void xpUpgradeRaisesGain() throws IOException {
        Warrior hero = new Warrior(40, 10);
        choose(hero, LevelUpChoice.Rarity.RARE, LevelUpChoice.LevelUpType.XP);
        assertEquals(1.5, hero.getXpGain(), "gain");
    }

    @Test
    void gunmanGetsMoreAmmo() throws IOException {
        Gunman hero = new Gunman(40, 10);
        hero.setAmmo(10);
        choose(hero, LevelUpChoice.Rarity.LEGENDARY, LevelUpChoice.LevelUpType.CLASS_SPECIFIC_1);
        assertEquals(40, hero.getMaxAmmo(), "max ammo");
        assertEquals(30, hero.getAmmo(), "ammo");
    }

    @Test
    void warriorGetsMoreLifeSteal() throws IOException {
        Warrior hero = new Warrior(40, 10);
        choose(hero, LevelUpChoice.Rarity.LEGENDARY, LevelUpChoice.LevelUpType.CLASS_SPECIFIC_1);
        assertEquals(0.3, hero.getLifeSteal(), "life steal");
    }

    @Test
    void mageGetsMoreMana() throws IOException {
        Mage hero = new Mage(40, 10);
        hero.setMana(2);
        choose(hero, LevelUpChoice.Rarity.LEGENDARY, LevelUpChoice.LevelUpType.CLASS_SPECIFIC_1);
        assertEquals(10, hero.getMaxMana(), "max mana");
        assertEquals(7, hero.getMana(), "mana");
    }

    @Test
    void gunmanReloadsFaster() throws IOException {
        Gunman hero = new Gunman(40, 10);
        choose(hero, LevelUpChoice.Rarity.LEGENDARY, LevelUpChoice.LevelUpType.CLASS_SPECIFIC_2);
        assertEquals(1.1, hero.getReloadSpeed(), "reload");
    }

    @Test
    void warriorGetsTougher() throws IOException {
        Warrior hero = new Warrior(40, 10);
        choose(hero, LevelUpChoice.Rarity.LEGENDARY, LevelUpChoice.LevelUpType.CLASS_SPECIFIC_2);
        assertEquals(0.45, hero.getHardness(), "hardness");
    }

    @Test
    void mageRegeneratesFaster() throws IOException {
        Mage hero = new Mage(40, 10);
        choose(hero, LevelUpChoice.Rarity.LEGENDARY, LevelUpChoice.LevelUpType.CLASS_SPECIFIC_2);
        assertEquals(1.15, hero.getManaReloadingSpeed(), "mana speed");
    }

    @ParameterizedTest
    @CsvSource({
            "1, 144, 50, 1.0",
            "2, 120, 60, 1.0",
            "3, 120, 50, 1.2"
    })
    void numberKeyPicksThatOption(char key, int maxHp, int damage, double gain) throws IOException {
        Warrior hero = new Warrior(40, 10);
        Arena arena = new Arena(100, 25, hero);
        List<LevelUpChoice> options = List.of(
                new LevelUpChoice(1, LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.HP),
                new LevelUpChoice(2, LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.DAMAGE),
                new LevelUpChoice(3, LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.XP));
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        LevelUpController controller = new LevelUpController(menu, arena, options, 1);
        controller.processKey(mock(Game.class), new KeyStroke(key, false, false));
        assertEquals(maxHp, hero.getMaxHP(), "max hp");
        assertEquals(damage, hero.getDamage(), "damage");
        assertEquals(gain, hero.getXpGain(), "gain");
    }

    @ParameterizedTest
    @CsvSource({
            "1, false",
            "2, true"
    })
    void nextScreenDependsOnLevelsLeft(int levels, boolean levelUpAgain) throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        LevelUpController controller = new LevelUpController(menu, arena, List.of(), 1);
        controller.setLevels(levels);
        controller.setOptions(List.of(new LevelUpChoice(1, LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.XP)));
        controller.processKey(game, new KeyStroke('1', false, false));
        ArgumentCaptor<State> next = ArgumentCaptor.forClass(State.class);
        verify(game).setState(next.capture());
        assertEquals(levelUpAgain, next.getValue() instanceof LevelUpState, "level up screen");
    }

    @Test
    void quitKeyClosesTheWindow() throws IOException {
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        when(game.getGui()).thenReturn(gui);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new LevelUpController(menu, arena, List.of(), 1).processKey(game, new KeyStroke('q', false, false));
        verify(gui).close();
    }

    @Test
    void closingTheTerminalStopsTheGame() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new LevelUpController(menu, arena, List.of(), 1).processKey(game, new KeyStroke(KeyType.EOF));
        verify(game).setRunning(false);
    }

    @Test
    void otherKeysDoNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new LevelUpController(menu, arena, List.of(), 1).processKey(game, new KeyStroke('x', false, false));
        verifyNoInteractions(game);
    }

    @Test
    void stepDoesNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new LevelUpController(menu, null, List.of(), 1).step(game, 100);
        verifyNoInteractions(game);
    }
}
