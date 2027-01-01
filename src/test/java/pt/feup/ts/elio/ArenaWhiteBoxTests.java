package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Runner;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.hero.Mage;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.junit.jupiter.api.Assertions.*;

class ArenaWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "0, 5, true",
            "-1, 5, false",
            "99, 5, true",
            "100, 5, false",
            "5, 0, true",
            "5, -1, false",
            "5, 29, true",
            "5, 30, false",
            "10, 10, false",
            "41, 0, true",
            "42, 0, false"
    })
    void canMoveRespectsBoundsHudAndHero(int x, int y, boolean free) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        assertEquals(free, arena.canMove(new Position(x, y)), "can move");
    }

    @Test
    void enemyBlocksTheCell() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.addEnemy(new Runner(20, 20, 0));
        assertFalse(arena.canMove(new Position(20, 20)), "occupied");
    }

    @Test
    void randomPositionIsFree() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        assertTrue(arena.canMove(arena.randomFreePosition()), "free");
    }

    @Test
    void warriorDamagesEnemyAndHeals() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setHP(50);
        Runner enemy = new Runner(20, 20, 0);
        arena.addEnemy(enemy);
        boolean hit = arena.damageEnemyAt(new Position(20, 20), 100);
        assertTrue(hit, "hit");
        assertTrue(enemy.isDead(), "enemy dead");
        assertEquals(65, hero.getHP(), "life steal");
    }

    @Test
    void mageDamagesWithoutHealing() {
        Mage hero = new Mage(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setHP(50);
        arena.addEnemy(new Runner(20, 20, 0));
        arena.damageEnemyAt(new Position(20, 20), 10);
        assertEquals(50, hero.getHP(), "hp");
    }

    @Test
    void damagingAnEmptyCellMisses() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.addEnemy(new Runner(20, 20, 0));
        assertFalse(arena.damageEnemyAt(new Position(21, 20), 10), "miss");
    }

    @ParameterizedTest
    @CsvSource({
            "100, 1",
            "200, 0"
    })
    void swordEffectExpires(long millis, int remaining) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.spawnSword(new Position(1, 1), "_", "#FFFFFF", 0.150);
        arena.updateSword(millis);
        assertEquals(remaining, arena.getEffects().size(), "effects");
    }

    @ParameterizedTest
    @CsvSource({
            "0, 70",
            "1, 10"
    })
    void finishedWaveHealsHalf(int previousWave, int hp) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setHP(10);
        arena.getWaveManager().setCurrentWave(1);
        arena.updateHero(previousWave, 0);
        assertEquals(hp, hero.getHP(), "hp");
    }

    @ParameterizedTest
    @CsvSource({
            "5, 2, 0, 10",
            "4, 2, 999, 0",
            "9, 0, 1999, 0",
            "9, 0, 2000, 10"
    })
    void shieldRegeneratesAfterBothDelays(double sinceDamage, double sinceRegen, long millis, int shield) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setMaxShield(50);
        hero.setLastTimeTakenDamage(sinceDamage);
        hero.setLastTimeShieldRegenerated(sinceRegen);
        arena.updateHero(0, millis);
        assertEquals(shield, hero.getShield(), "shield");
    }

    @Test
    void updateHeroReloadsResource() {
        Mage hero = new Mage(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setMana(0);
        arena.updateHero(0, 2300);
        assertEquals(1, hero.getMana(), "mana");
    }

    @ParameterizedTest
    @CsvSource({
            "0, true",
            "1, false"
    })
    void gameIsOverWhenHeroDies(int hp, boolean over) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setHP(hp);
        assertEquals(over, arena.isGameOver(), "over");
    }

    @Test
    void heroLevelUpIsReported() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setXp(100);
        assertEquals(1, arena.isHeroLevelUp(), "levels");
    }

    @Test
    void timeAccumulates() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.increaseTime(25);
        arena.increaseTime(25);
        assertEquals(50, arena.getTimePlayed(), "time");
    }

    @Test
    void backgroundColorCanChange() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.setBackgroundColor("#000000");
        assertEquals("#000000", arena.getBackgroundColor(), "color");
    }

    @ParameterizedTest
    @CsvSource({
            "10, 10, 10, 10",
            "42, 0, 41, 0",
            "57, 0, 58, 0",
            "45, 0, 45, 1",
            "50, 1, 50, 2"
    })
    void heroLeavesHudToNeighbor(int x, int y, int newX, int newY) {
        Warrior hero = new Warrior(x, y);
        Arena arena = new Arena(100, 30, hero);
        arena.checkIfHeroInIllegalPosition();
        assertEquals(new Position(newX, newY), hero.getPosition(), "position");
    }

    @Test
    void heroLeavesResourceBarUpwards() {
        Gunman hero = new Gunman(5, 29);
        Arena arena = new Arena(100, 30, hero);
        arena.checkIfHeroInIllegalPosition();
        assertEquals(new Position(5, 28), hero.getPosition(), "position");
    }

    @Test
    void heroWithNoFreeNeighborTeleports() {
        Warrior hero = new Warrior(50, 0);
        Arena arena = new Arena(100, 30, hero);
        arena.checkIfHeroInIllegalPosition();
        assertFalse(arena.checkHitboxCollision(hero.getPosition()), "outside HUD");
    }

    @Test
    void updateStartsTheFirstWave() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.update(2000);
        assertEquals(1, arena.getWaveManager().getCurrentWave(), "wave");
        assertEquals(7, arena.getEnemies().size(), "enemies");
        assertTrue(arena.getActiveProjectiles().isEmpty(), "projectiles");
    }
}
