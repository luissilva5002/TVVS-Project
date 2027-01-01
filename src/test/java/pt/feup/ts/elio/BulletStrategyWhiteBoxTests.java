package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.attackStrategies.BulletStrategy;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.ArgumentMatchers.anyString;

class BulletStrategyWhiteBoxTests {

    @Test
    void shootsAfterCooldown() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(101L);
        Gunman hero = new Gunman(0, 0);

        new BulletStrategy().attack(hero, arena);

        verify(arena).spawnProjectile(hero.getPosition(), Hero.Direction.NONE, hero.getDamage(), 20f, "#FFFF00", 15, "•");
    }

    @Test
    void doesNotShootDuringCooldown() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(100L);
        Gunman hero = new Gunman(0, 0);

        new BulletStrategy().attack(hero, arena);

        verify(arena, never()).spawnProjectile(any(), any(), anyInt(), anyFloat(), anyString(), anyInt(), anyString());
    }

    @Test
    void doesNotShootWhenEmpty() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(101L);
        Gunman hero = new Gunman(0, 0);
        hero.setAmmo(0);

        new BulletStrategy().attack(hero, arena);

        verify(arena, never()).spawnProjectile(any(), any(), anyInt(), anyFloat(), anyString(), anyInt(), anyString());
    }

    @Test
    void doesNotShootWhileReloading() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(101L);
        Gunman hero = new Gunman(0, 0);
        hero.flipReloading();

        new BulletStrategy().attack(hero, arena);

        verify(arena, never()).spawnProjectile(any(), any(), anyInt(), anyFloat(), anyString(), anyInt(), anyString());
    }
}
