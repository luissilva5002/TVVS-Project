package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.hero.Gunman;

import static org.junit.jupiter.api.Assertions.*;

class GunmanWhiteBoxTests {

    @Test
    void reloadStartsWhenAmmoIsMissing() {
        Gunman gunman = new Gunman(0, 0);
        gunman.setAmmo(5);
        gunman.setReloadTimer(1);
        gunman.reload();
        assertTrue(gunman.isReloading(), "reloading");
        assertEquals(0.0, gunman.getReloadTimer(), "timer");
    }

    @Test
    void fullMagazineDoesNotReload() {
        Gunman gunman = new Gunman(0, 0);
        gunman.reload();
        assertFalse(gunman.isReloading(), "reloading");
    }

    @Test
    void secondReloadKeepsProgress() {
        Gunman gunman = new Gunman(0, 0);
        gunman.setAmmo(5);
        gunman.reload();
        gunman.setReloadTimer(1);
        gunman.reload();
        assertTrue(gunman.isReloading(), "reloading");
        assertEquals(1.0, gunman.getReloadTimer(), "timer");
    }

    @ParameterizedTest
    @CsvSource({
            // reloading, elapsed ms, ammo after, still reloading
            "false, 5000,  5, false",
            "true,  2199,  5, true",
            "true,  2200, 20, false"
    })
    void reloadFinishesAfterReloadTime(boolean reloading, long millis, int ammo, boolean stillReloading) {
        Gunman gunman = new Gunman(0, 0);
        gunman.setAmmo(5);
        gunman.setReloadTimer(0);
        Runnable start = reloading ? gunman::reload : () -> { };
        start.run();

        gunman.updateResource(millis);

        assertEquals(ammo, gunman.getResource(), "ammo");
        assertEquals(stillReloading, gunman.isReloading(), "reloading");
    }

    @ParameterizedTest
    @CsvSource({"20, 19", "1, 0", "0, 0"})
    void shootingNeverGoesBelowZero(int before, int after) {
        Gunman gunman = new Gunman(0, 0);
        gunman.setAmmo(before);

        gunman.decreaseResource();

        assertEquals(after, gunman.getAmmo(), "ammo");
    }

    @ParameterizedTest
    @CsvSource({
            // max ammo, ammo, hitbox
            "20, 20, 16",
            "20,  0, 26",
            "99, 20, 40"
    })
    void hitboxFollowsAmmoBarText(int maxAmmo, int ammo, int hitbox) {
        Gunman gunman = new Gunman(0, 0);
        gunman.setMaxAmmo(maxAmmo);
        gunman.setAmmo(ammo);

        gunman.updateResourceHitbox();

        assertEquals(hitbox, gunman.getResourceHitbox(), "hitbox");
    }

    @Test
    void hitboxIncludesReloadIcon() {
        Gunman gunman = new Gunman(0, 0);
        gunman.setAmmo(5);
        gunman.reload();
        gunman.updateResourceHitbox();
        int expected = 17;
        assertEquals(expected, gunman.getResourceHitbox(), "hitbox");
    }
}
