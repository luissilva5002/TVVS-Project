package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.arena.ProjectileManager;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class ProjectileManagerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "false, true, 15, 1",
            "true, true, 15, 0",
            "false, false, 15, 0",
            "false, true, 0, 0"
    })
    void projectileIsRemovedWhenItStops(boolean hits, boolean free, int range, int remaining) {
        Arena arena = mock(Arena.class);
        when(arena.damageEnemyAt(any(), anyInt())).thenReturn(hits);
        when(arena.canMove(any())).thenReturn(free);
        ProjectileManager manager = new ProjectileManager(arena);
        manager.spawnProjectile(new Position(5, 5), Hero.Direction.RIGHT, 7, 10, "#FFFFFF", range, "*");
        manager.updateProjectiles(100);
        assertEquals(remaining, manager.getActiveProjectiles().size(), "active");
    }
}
