package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.hero.Mage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MageMutationTests {
    @Test
    void reloadTimeAccumulatesWhileManaIsMissing() {
        Mage mage = new Mage(1, 1);
        mage.setMana(0);

        mage.updateResource(100);

        assertEquals(0.1, mage.getLastReloaded(), 1e-9);
    }
}
