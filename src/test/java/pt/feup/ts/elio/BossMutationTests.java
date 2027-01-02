package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.enemy.Boss;
import pt.feup.ts.elio.model.movingStrategies.SmartStrategy;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class BossMutationTests {
    @Test
    void bossUsesTheSmartStrategy() {
        Boss boss = new Boss(1, 1, 10);

        assertInstanceOf(SmartStrategy.class, boss.getStrategy());
    }
}
