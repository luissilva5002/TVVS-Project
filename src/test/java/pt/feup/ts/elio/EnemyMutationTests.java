package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EnemyMutationTests {
    @Test
    void lastMovedReturnsTheStoredTime() {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.CRAWLER, new Position(1, 1), 1);

        enemy.setLastMoved(1.5);

        assertEquals(1.5, enemy.getLastMoved());
    }
}
