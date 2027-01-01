package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.model.attackStrategies.SwordAttackStrategy;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;

class SwordAttackStrategyWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "UP,    _, 5, 4, 4, 4, 6, 4",
            "DOWN,  _, 5, 6, 4, 6, 6, 6",
            "LEFT,  '|', 4, 5, 4, 4, 4, 6",
            "RIGHT, '|', 6, 5, 6, 4, 6, 6"
    })
    void slashHitsThreeCellsInFront(Hero.Direction direction, String symbol,
                                    int x1, int y1, int x2, int y2, int x3, int y3) {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(501L);
        Warrior hero = new Warrior(5, 5);
        hero.setDirection(direction);

        new SwordAttackStrategy().attack(hero, arena);

        List<Position> targets = List.of(new Position(x1, y1), new Position(x2, y2), new Position(x3, y3));
        targets.forEach(target -> verify(arena).spawnSword(target, symbol, "#FFFFFF", 0.150));
        targets.forEach(target -> verify(arena).damageEnemyAt(target, hero.getDamage()));
    }

    @ParameterizedTest
    @CsvSource({"NONE, 501", "UP, 500"})
    void noHitWithoutDirectionOrDuringCooldown(Hero.Direction direction, long time) {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(time);
        Warrior hero = new Warrior(5, 5);
        hero.setDirection(direction);

        new SwordAttackStrategy().attack(hero, arena);

        verify(arena, never()).damageEnemyAt(any(), anyInt());
    }
}
