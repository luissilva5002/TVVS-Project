package pt.feup.ts.elio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArenaMutationTests {
    private Gunman hero;
    private Arena arena;

    @BeforeEach
    void setUp() {
        hero = new Gunman(50, 10);
        arena = new Arena(100, 25, hero);
    }

    @Test
    void updateHeroAddsTheElapsedSecondsSinceTheLastDamage() {
        hero.setLastTimeTakenDamage(1.0);

        arena.updateHero(0, 500);

        assertEquals(1.5, hero.getLastTimeTakenDamage(), 1e-9);
    }

    @Test
    void updateAdvancesTheHero() {
        arena.update(500);

        assertEquals(0.5, hero.getLastTimeTakenDamage(), 1e-9);
    }

    @Test
    void updateRemovesDeadEnemies() {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.CRAWLER, new Position(10, 10), 1);
        enemy.setHP(0);
        arena.addEnemy(enemy);

        arena.update(100);

        assertTrue(arena.getEnemies().isEmpty());
    }

    @Test
    void updateExpiresSwordEffects() {
        arena.spawnSword(new Position(10, 10), "|", "#FFFFFF", 0.05);

        arena.update(100);

        assertTrue(arena.getEffects().isEmpty());
    }

    @Test
    void updateMovesProjectiles() {
        arena.spawnProjectile(new Position(20, 10), Hero.Direction.RIGHT, 1, 1, "#FFFF00", 50, "*");

        arena.update(100);

        assertEquals(new Position(21, 10), arena.getActiveProjectiles().get(0).getPosition());
    }

    @Test
    void updateMovesTheHeroOutOfTheHudArea() {
        hero.setPosition(new Position(0, 0));

        arena.update(100);

        assertNotEquals(new Position(0, 0), hero.getPosition());
    }
}
