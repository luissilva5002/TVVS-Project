package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.arena.EnemiesManager;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class EnemiesManagerWhiteBoxTests {

    @Test
    void deadEnemyIsRemovedAndGivesXp() {
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(1, 1));
        Enemy enemy = mock(Enemy.class);
        when(enemy.getSpeed()).thenReturn(1.0);
        EnemiesManager manager = new EnemiesManager(arena);
        manager.addEnemy(enemy);
        when(enemy.isDead()).thenReturn(true);
        when(enemy.getXpReward()).thenReturn(80);
        manager.updateEnemies(100);
        assertTrue(manager.getEnemies().isEmpty(), "removed");
        verify(hero).addXp(80);
    }

    @Test
    void enemyWaitsForItsTurn() {
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(1, 1));
        Enemy enemy = mock(Enemy.class);
        when(enemy.getSpeed()).thenReturn(1.0);
        EnemiesManager manager = new EnemiesManager(arena);
        manager.addEnemy(enemy);
        manager.updateEnemies(100);
        verify(enemy, never()).move(arena);
    }

    @Test
    void enemyMovesToFreeCell() {
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(1, 1));
        Enemy enemy = mock(Enemy.class);
        when(enemy.getSpeed()).thenReturn(1.0);
        EnemiesManager manager = new EnemiesManager(arena);
        manager.addEnemy(enemy);
        when(enemy.getLastMoved()).thenReturn(10.0);
        when(enemy.move(arena)).thenReturn(new Position(5, 5));
        when(arena.canMove(new Position(5, 5))).thenReturn(true);
        manager.updateEnemies(100);
        verify(enemy).setPosition(new Position(5, 5));
        verify(enemy).setLastMoved(0);
    }

    @Test
    void enemyStaysWhenCellIsBlocked() {
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(1, 1));
        Enemy enemy = mock(Enemy.class);
        when(enemy.getSpeed()).thenReturn(1.0);
        EnemiesManager manager = new EnemiesManager(arena);
        manager.addEnemy(enemy);
        when(enemy.getLastMoved()).thenReturn(10.0);
        when(enemy.move(arena)).thenReturn(new Position(5, 5));
        manager.updateEnemies(100);
        verify(enemy, never()).setPosition(any());
    }

    @Test
    void enemyAttacksHeroInsteadOfMoving() {
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(1, 1));
        Enemy enemy = mock(Enemy.class);
        when(enemy.getSpeed()).thenReturn(1.0);
        EnemiesManager manager = new EnemiesManager(arena);
        manager.addEnemy(enemy);
        when(enemy.getLastMoved()).thenReturn(10.0);
        when(enemy.move(arena)).thenReturn(new Position(1, 1));
        when(enemy.getDamage()).thenReturn(12);
        manager.updateEnemies(100);
        verify(hero).takeDamage(12);
        verify(enemy, never()).setPosition(any());
    }
}
