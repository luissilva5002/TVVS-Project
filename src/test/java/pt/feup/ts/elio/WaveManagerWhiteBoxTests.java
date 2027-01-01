package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import org.mockito.ArgumentCaptor;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.arena.WaveManager;
import pt.feup.ts.elio.model.enemy.Enemy;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class WaveManagerWhiteBoxTests {

    @Test
    void waveContinuesWhileEnemiesLive() {
        Arena arena = mock(Arena.class);
        when(arena.randomFreePosition()).thenReturn(new Position(5, 5));
        WaveManager waves = new WaveManager(arena);
        when(arena.getEnemies()).thenReturn(List.of(mock(Enemy.class)));
        waves.update(5000);
        assertEquals(0, waves.getCurrentWave(), "wave");
    }

    @ParameterizedTest
    @CsvSource({
            "1999, 0, 0",
            "2000, 1, 7"
    })
    void firstWaveStartsAfterDelay(long millis, int wave, int enemies) {
        Arena arena = mock(Arena.class);
        when(arena.randomFreePosition()).thenReturn(new Position(5, 5));
        WaveManager waves = new WaveManager(arena);
        waves.update(millis);
        assertEquals(wave, waves.getCurrentWave(), "wave");
        verify(arena, times(enemies)).addEnemy(any());
    }

    @Test
    void delayRestartsAfterEachWave() {
        Arena arena = mock(Arena.class);
        when(arena.randomFreePosition()).thenReturn(new Position(5, 5));
        WaveManager waves = new WaveManager(arena);
        waves.update(2000);
        waves.update(1999);
        assertEquals(1, waves.getCurrentWave(), "wave");
    }

    @ParameterizedTest
    @CsvSource({
            "9",
            "29"
    })
    void everyTenthWaveIsABoss(int previous) {
        Arena arena = mock(Arena.class);
        when(arena.randomFreePosition()).thenReturn(new Position(5, 5));
        WaveManager waves = new WaveManager(arena);
        waves.setCurrentWave(previous);
        waves.update(2000);
        ArgumentCaptor<Enemy> spawned = ArgumentCaptor.forClass(Enemy.class);
        verify(arena).addEnemy(spawned.capture());
        assertEquals(Enemy.EnemyType.BOSS, spawned.getValue().getType(), "type");
    }

    @Test
    void gameFinishesAfterLastWave() {
        Arena arena = mock(Arena.class);
        when(arena.randomFreePosition()).thenReturn(new Position(5, 5));
        WaveManager waves = new WaveManager(arena);
        waves.setCurrentWave(30);
        waves.update(2000);
        waves.update(2000);
        assertTrue(waves.isFinished(), "finished");
        assertEquals(31, waves.getCurrentWave(), "wave");
        verify(arena, never()).addEnemy(any());
    }

    @Test
    void newGameIsNotFinished() {
        Arena arena = mock(Arena.class);
        when(arena.randomFreePosition()).thenReturn(new Position(5, 5));
        WaveManager waves = new WaveManager(arena);
        assertFalse(waves.isFinished(), "finished");
    }
}
