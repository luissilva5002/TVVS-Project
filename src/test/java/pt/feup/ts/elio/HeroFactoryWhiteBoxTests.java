package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.HeroFactory;

import static org.junit.jupiter.api.Assertions.*;

class HeroFactoryWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({"WARRIOR, 120, 50", "MAGE, 100, 40", "GUNMAN, 80, 20"})
    void createsHeroOfRequestedType(Hero.HeroType type, int maxHp, int damage) {
        Hero hero = HeroFactory.createHero(type, new Position(3, 4));

        assertEquals(type, hero.getType(), "type");
        assertEquals(maxHp, hero.getMaxHP(), "max hp");
        assertEquals(damage, hero.getDamage(), "damage");
        assertEquals(new Position(3, 4), hero.getPosition(), "position");
    }
}
