package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.arena.HUDManager;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HUDManagerWhiteBoxTests {

    @Test
    void hpBarGrowsWithDigits() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = mock(Arena.class);
        when(arena.getHero()).thenReturn(hero);
        when(arena.getWidth()).thenReturn(100);
        when(arena.getHeight()).thenReturn(30);
        HUDManager hud = new HUDManager(arena);
        hud.updateBarHitboxes();
        assertEquals(32, hud.getHpBarHitbox(), "hp bar");
    }

    @ParameterizedTest
    @CsvSource({
            "9, 29",
            "10, 30",
            "50, 31"
    })
    void xpBarDependsOnLevel(int level, int width) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = mock(Arena.class);
        when(arena.getHero()).thenReturn(hero);
        when(arena.getWidth()).thenReturn(100);
        when(arena.getHeight()).thenReturn(30);
        HUDManager hud = new HUDManager(arena);
        hero.setLevel(level);
        hud.updateBarHitboxes();
        assertEquals(width, hud.getXpBarHitbox(), "xp bar");
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0, 0",
            "50, 0, 19",
            "50, 50, 20",
            "200, 200, 32"
    })
    void shieldBarFollowsShield(int max, int shield, int width) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = mock(Arena.class);
        when(arena.getHero()).thenReturn(hero);
        when(arena.getWidth()).thenReturn(100);
        when(arena.getHeight()).thenReturn(30);
        HUDManager hud = new HUDManager(arena);
        hero.setMaxShield(max);
        hero.setShield(shield);
        hud.updateBarHitboxes();
        assertEquals(width, hud.getShieldBarHitbox(), "shield bar");
    }

    @ParameterizedTest
    @CsvSource({
            "31, 0, true",
            "32, 0, false",
            "41, 0, false",
            "42, 0, true",
            "57, 0, true",
            "58, 0, false",
            "70, 0, false",
            "71, 0, true",
            "19, 1, true",
            "20, 1, false",
            "47, 1, false",
            "48, 1, true",
            "52, 1, true",
            "53, 1, false",
            "0, 15, false",
            "0, 29, false"
    })
    void detectsHudCells(int x, int y, boolean covered) {
        Warrior hero = new Warrior(10, 10);
        Arena arena = mock(Arena.class);
        when(arena.getHero()).thenReturn(hero);
        when(arena.getWidth()).thenReturn(100);
        when(arena.getHeight()).thenReturn(30);
        HUDManager hud = new HUDManager(arena);
        hero.setMaxShield(50);
        hero.setShield(50);
        hud.updateBarHitboxes();
        assertEquals(covered, hud.checkHitboxCollision(new Position(x, y)), "covered");
    }
}
