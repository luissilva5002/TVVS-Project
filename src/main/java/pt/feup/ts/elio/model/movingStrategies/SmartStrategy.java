package pt.feup.ts.elio.model.movingStrategies;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;

public class SmartStrategy implements MovingStrategy {
    private final RandomStrategy random;
    private final ChaseHeroStrategy chaseHero;
    private final RoamToCenterStrategy roamToCenter;

    //needed for testing reasons
    public SmartStrategy(RandomStrategy random, ChaseHeroStrategy chaseHero, RoamToCenterStrategy roamToCenter){
        this.random = random;
        this.chaseHero = chaseHero;
        this.roamToCenter = roamToCenter;
    }

    public SmartStrategy(){
        this(new RandomStrategy(), new ChaseHeroStrategy(), new RoamToCenterStrategy());
    }

    /**
     * Chooses the enemy's next position from its distance to the hero and to
     * the arena center. The center is half the arena width and half the arena
     * height, both truncated to {@code int}. When the absolute difference on
     * x and the absolute difference on y between the enemy and the hero are
     * both less than or equal to 10, the enemy chases the hero. Otherwise,
     * when the absolute difference on x to the center is less than or equal
     * to 10 and the absolute difference on y to the center is less than or
     * equal to 7, the enemy moves at random. In every other case the enemy
     * moves toward the center.
     */
    @Override
    public Position move(Enemy enemy, Arena arena) {
        int enemyX = enemy.getPosition().getX();
        int enemyY = enemy.getPosition().getY();
        int heroX = arena.getHero().getPosition().getX();
        int heroY = arena.getHero().getPosition().getY();
        int centerX = arena.getWidth()/2;
        int centerY = arena.getHeight()/2;
        if( Math.abs(enemyX - heroX) <= 10 && Math.abs(enemyY - heroY) <= 10){
            return chaseHero.move(enemy, arena);
        }
        if (Math.abs(enemyX - centerX) <= 10 && Math.abs(enemyY - centerY) <= 7)
            return random.move(enemy, arena);
        return roamToCenter.move(enemy, arena);
    }
}
