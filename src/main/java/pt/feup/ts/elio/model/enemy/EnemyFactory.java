package pt.feup.ts.elio.model.enemy;

import pt.feup.ts.elio.model.Position;

public class EnemyFactory {
    /**
     * Creates the enemy of {@code type} at ({@code x}, {@code y}).
     * Damage and experience are that type's base values multiplied by 1.2
     * raised to {@code wave}, then truncated to {@code int}. A crawler uses
     * bases 30 and 120, a bruiser 20 and 100, a runner 10 and 80, and a boss
     * 80 and 300.
     */
    public static Enemy createEnemy(Enemy.EnemyType type, int x, int y, int wave){
        return switch (type) {
            case CRAWLER -> new Crawler(x, y, wave);
            case BRUISER -> new Bruiser(x, y, wave);
            case RUNNER -> new Runner(x, y, wave);
            case BOSS -> new Boss(x, y, wave);
        };
    }

    public static Enemy createEnemy(Enemy.EnemyType type, Position position, int wave){
        return createEnemy(type, position.getX(), position.getY(), wave);
    }
}
