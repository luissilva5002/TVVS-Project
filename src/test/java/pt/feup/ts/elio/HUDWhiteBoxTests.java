package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Map;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.AmmoBar;
import pt.feup.ts.elio.model.HUD.HPBar;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.model.HUD.ManaBar;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.HeroFactory;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.junit.jupiter.api.Assertions.*;

class HUDWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({"WARRIOR, 5", "MAGE, 6", "GUNMAN, 6"})
    void hasTheBarsOfTheHero(Hero.HeroType type, int bars) {
        Arena arena = new Arena(100, 30, HeroFactory.createHero(type, 10, 10));

        HUD hud = new HUD(arena);

        assertEquals(bars, hud.getElements().size(), "bars");
    }

    @ParameterizedTest
    @CsvSource({"MAGE", "GUNMAN"})
    void resourceBarDependsOnHero(Hero.HeroType type) {
        Arena arena = new Arena(100, 30, HeroFactory.createHero(type, 10, 10));
        Map<Hero.HeroType, Class<?>> expected = Map.of(Hero.HeroType.MAGE, ManaBar.class, Hero.HeroType.GUNMAN, AmmoBar.class);

        HUD hud = new HUD(arena);

        assertInstanceOf(expected.get(type), hud.getElements().get(4), "resource bar");
    }

    @Test
    void updateRefreshesEveryBar() {
        Arena arena = new Arena(100, 30, new Warrior(10, 10));
        HUD hud = new HUD(arena);
        arena.getHero().setHP(33);
        hud.update(arena);
        assertEquals(33, ((HPBar) hud.getElements().get(0)).getHP(), "hp");
    }
}
