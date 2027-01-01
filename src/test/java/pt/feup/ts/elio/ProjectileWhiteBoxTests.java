package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.attackStrategies.Projectile;

import static org.junit.jupiter.api.Assertions.*;

class ProjectileWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({"NONE, 5, 5", "UP, 5, 4", "DOWN, 5, 6", "LEFT, 4, 5", "RIGHT, 6, 5"})
    void movesInItsDirection(Hero.Direction direction, int x, int y) {
        Projectile projectile = new Projectile();
        projectile.init(new Position(5, 5), direction, 7, 10, "#FFFFFF", 1, "*");

        projectile.projectileMove(0);

        assertEquals(new Position(x, y), projectile.getPosition(), "position");
    }

    @ParameterizedTest
    @CsvSource({"0.04, 6", "0.05, 7"})
    void waitsBetweenMoves(double seconds, int x) {
        Projectile projectile = new Projectile();
        projectile.init(new Position(5, 5), Hero.Direction.RIGHT, 7, 10, "#FFFFFF", 1, "*");
        projectile.projectileMove(0);

        projectile.projectileMove(seconds);

        assertEquals(x, projectile.getPosition().getX(), "x");
    }

    @ParameterizedTest
    @CsvSource({"6, false", "7, true"})
    void rangeIsExceededPastTheMaximum(int x, boolean exceeded) {
        Projectile projectile = new Projectile();
        projectile.init(new Position(5, 5), Hero.Direction.RIGHT, 7, 10, "#FFFFFF", 1, "*");
        projectile.setPosition(new Position(x, 5));

        assertEquals(exceeded, projectile.rangeExceeded(), "range");
    }

    @Test
    void initStoresAppearance() {
        Projectile projectile = new Projectile();

        projectile.init(new Position(5, 5), Hero.Direction.UP, 7, 10, "#FFFFFF", 1, "*");

        assertEquals(7, projectile.getDamage(), "damage");
        assertEquals("#FFFFFF", projectile.getColor(), "color");
        assertEquals("*", projectile.getSymbol(), "symbol");
    }
}
