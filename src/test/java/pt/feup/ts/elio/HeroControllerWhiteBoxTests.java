package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Map;
import java.util.function.Consumer;
import pt.feup.ts.elio.controller.HeroController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.AttackStrategy;
import pt.feup.ts.elio.model.enemy.Runner;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class HeroControllerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "UP, 40, 9",
            "DOWN, 40, 11",
            "LEFT, 39, 10",
            "RIGHT, 41, 10"
    })
    void movesIntoAFreeCell(Hero.Direction direction, int x, int y) throws IOException {
        Warrior hero = new Warrior(40, 10);
        Arena arena = new Arena(100, 25, hero);
        HeroController controller = new HeroController(hero);
        Map<Hero.Direction, Consumer<Arena>> moves = Map.of(Hero.Direction.UP, controller::moveUp, Hero.Direction.DOWN, controller::moveDown,
                Hero.Direction.LEFT, controller::moveLeft, Hero.Direction.RIGHT, controller::moveRight);
        moves.get(direction).accept(arena);
        assertEquals(new Position(x, y), hero.getPosition(), "position");
        assertEquals(direction, hero.getDirection(), "direction");
    }

    @ParameterizedTest
    @CsvSource({
            "UP, 40, 9",
            "DOWN, 40, 11",
            "LEFT, 39, 10",
            "RIGHT, 41, 10"
    })
    void bumpingIntoAnEnemyHurts(Hero.Direction direction, int x, int y) throws IOException {
        Warrior hero = new Warrior(40, 10);
        Arena arena = new Arena(100, 25, hero);
        HeroController controller = new HeroController(hero);
        Map<Hero.Direction, Consumer<Arena>> moves = Map.of(Hero.Direction.UP, controller::moveUp, Hero.Direction.DOWN, controller::moveDown,
                Hero.Direction.LEFT, controller::moveLeft, Hero.Direction.RIGHT, controller::moveRight);
        arena.addEnemy(new Runner(x, y, 0));
        arena.addEnemy(new Runner(1, 20, 0));
        moves.get(direction).accept(arena);
        assertEquals(new Position(40, 10), hero.getPosition(), "position");
        assertEquals(111, hero.getHP(), "hp");
    }

    @ParameterizedTest
    @CsvSource({
            "NONE, 0",
            "UP, 1"
    })
    void attacksOnlyWhenFacingSomewhere(Hero.Direction direction, int calls) throws IOException {
        AttackStrategy strategy = mock(AttackStrategy.class);
        Warrior hero = new Warrior(40, 10);
        Arena arena = new Arena(100, 25, hero);
        hero.setAttackStrategy(strategy);
        hero.setDirection(direction);
        new HeroController(hero).attack(arena);
        verify(strategy, times(calls)).attack(hero, arena);
    }

    @Test
    void keysAndTimeAreIgnored() throws IOException {
        Game game = mock(Game.class);
        Warrior hero = new Warrior(40, 10);
        HeroController controller = new HeroController(hero);
        controller.processKey(game, new KeyStroke('w', false, false));
        controller.step(game, 100);
        verifyNoInteractions(game);
    }
}
