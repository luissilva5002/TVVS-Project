package pt.feup.ts.elio.model.movingStrategies;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;

public interface MovingStrategy {
    Position move(Enemy enemy, Arena arena);
}
