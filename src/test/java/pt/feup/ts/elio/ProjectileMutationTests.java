package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ProjectileMutationTests {
    @Test
    void rangeCountsHorizontalAndVerticalDistanceTogether() {
        Projectile projectile = new Projectile();
        projectile.init(new Position(0, 0), Hero.Direction.RIGHT, 1, 1.0, "#FFFF00", 3, "*");
        projectile.setPosition(new Position(2, 2));

        assertTrue(projectile.rangeExceeded());
    }
}
