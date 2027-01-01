package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.SwordAttack;

import static org.junit.jupiter.api.Assertions.*;

class SwordAttackWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({"0.1, true", "0.15, false", "0.2, false"})
    void effectLastsForItsDuration(double elapsed, boolean active) {
        SwordAttack attack = new SwordAttack(new Position(1, 1), "_", "#FFFFFF", 0.15);

        attack.decreaseDuration(elapsed);

        assertEquals(active, attack.isActive(), "active");
    }
}
