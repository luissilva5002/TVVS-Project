package pt.feup.ts.elio.model.attackStrategies;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;

public abstract class RangedStrategy implements AttackStrategy {
    private static int DEFAULT_PROJECTILE_RANGE = 15;

    public void shoot(Hero hero,Arena arena, int speed, String color, String symbol, int damage) {
        Position startPosition = hero.getPosition();
        arena.spawnProjectile(startPosition, hero.getDirection(), damage, speed, color, DEFAULT_PROJECTILE_RANGE, symbol);
    }
}
