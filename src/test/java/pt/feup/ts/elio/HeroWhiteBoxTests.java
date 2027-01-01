package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.hero.Mage;

import static org.junit.jupiter.api.Assertions.*;

class HeroWhiteBoxTests {

    @Test
    void addXpAppliesGain() {
        Mage hero = new Mage(0, 0);
        hero.setXpGain(1.5);
        hero.addXp(10);
        int expected = 15;
        assertEquals(expected, hero.getXp(), "xp");
    }

    @Test
    void noLevelUpBelowThreshold() {
        Mage hero = new Mage(0, 0);
        hero.setXp(99);
        int levels = hero.isLevelUp();
        assertEquals(0, levels, "levels");
    }

    @ParameterizedTest
    @CsvSource({
            // xp, levels gained, new level, xp left, next threshold, max hp
            "100, 1, 2,  0, 130, 120",
            "230, 2, 3,  0, 169, 140"
    })
    void levelUpConsumesXp(int xp, int levels, int level, int xpLeft, int nextXp, int maxHp) {
        Mage hero = new Mage(0, 0);
        hero.setXp(xp);

        int gained = hero.isLevelUp();

        assertEquals(levels, gained, "levels");
        assertEquals(level, hero.getLevel(), "level");
        assertEquals(xpLeft, hero.getXp(), "xp left");
        assertEquals(nextXp, hero.getXpToNextLevel(), "threshold");
        assertEquals(maxHp, hero.getMaxHP(), "max hp");
        assertEquals(maxHp, hero.getHP(), "hp");
    }

    @Test
    void noLevelUpAtCap() {
        Mage hero = new Mage(0, 0);
        hero.setLevel(hero.getLevelCap());
        hero.setXp(1000);
        int levels = hero.isLevelUp();
        assertEquals(0, levels, "levels");
    }

    @Test
    void levelUpStopsAtCap() {
        Mage hero = new Mage(0, 0);
        hero.setLevel(49);
        hero.setXp(1000);
        int levels = hero.isLevelUp();
        assertEquals(1, levels, "levels");
        assertEquals(hero.getXpToNextLevel(), hero.getXp(), "xp bar full");
    }

    @Test
    void regenerateShieldAddsAFifth() {
        Mage hero = new Mage(0, 0);
        hero.setMaxShield(50);
        hero.setLastTimeShieldRegenerated(5);
        hero.regenerateShield();
        int expected = 10;
        assertEquals(expected, hero.getShield(), "shield");
        assertEquals(0.0, hero.getLastTimeShieldRegenerated(), "timer");
    }

    @Test
    void shieldIsCappedAtMaximum() {
        Mage hero = new Mage(0, 0);
        hero.setMaxShield(30);
        hero.setShield(100);
        hero.addShield(5);
        assertEquals(hero.getMaxShield(), hero.getShield(), "shield");
    }

    @ParameterizedTest
    @CsvSource({
            // shield, damage, shield left, hp left
            " 0, 10,  0, 90",
            "20, 10, 10, 100",
            "10, 10,  0, 100",
            " 4, 10,  0, 94"
    })
    void shieldAbsorbsDamageFirst(int shield, int damage, int shieldLeft, int hpLeft) {
        Mage hero = new Mage(0, 0);
        hero.setMaxShield(20);
        hero.setShield(shield);
        hero.setLastTimeTakenDamage(5);

        hero.takeDamage(damage);

        assertEquals(shieldLeft, hero.getShield(), "shield");
        assertEquals(hpLeft, hero.getHP(), "hp");
        assertEquals(0.0, hero.getLastTimeTakenDamage(), "timer");
    }

    @Test
    void healingIsCappedAtMaximum() {
        Mage hero = new Mage(0, 0);
        hero.gainHP(50);
        assertEquals(hero.getMaxHP(), hero.getHP(), "hp");
    }

    @Test
    void setHpIsCappedAtMaximum() {
        Mage hero = new Mage(0, 0);
        hero.setHP(500);
        assertEquals(hero.getMaxHP(), hero.getHP(), "hp");
    }

    @Test
    void heroWithNoHpIsDead() {
        Mage hero = new Mage(0, 0);
        hero.setHP(0);
        assertTrue(hero.isDead(), "dead");
    }

    @Test
    void heroWithOneHpIsAlive() {
        Mage hero = new Mage(0, 0);
        hero.setHP(1);
        assertFalse(hero.isDead(), "alive");
    }
}
