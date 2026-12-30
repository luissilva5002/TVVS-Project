package pt.feup.ts.elio.model.enemy;

import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.movingStrategies.MovingStrategy;
import pt.feup.ts.elio.model.movingStrategies.SmartStrategy;

import static pt.feup.ts.elio.model.enemy.Enemy.EnemyType.BOSS;
import static java.lang.Math.pow;

public class Boss extends Enemy {
    
    public Boss(Position position, int wave) {
        super(position, 500,  "#FF4000", BOSS, (int)(pow(1.2, wave) * 80), (int)(pow(1.2, wave) * 300), 1);
    }

    public Boss(int x, int y, int wave) { this(new Position(x,y), wave); }

    @Override
    public MovingStrategy createStrategy() {
        return new SmartStrategy();
    }
}
