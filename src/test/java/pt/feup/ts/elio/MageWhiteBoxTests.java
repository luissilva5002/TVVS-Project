package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.hero.Mage;

import static org.junit.jupiter.api.Assertions.*;

class MageWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({"5, 4", "1, 0", "0, 0"})
    void castingNeverGoesBelowZero(int before, int after) {
        Mage mage = new Mage(0, 0);
        mage.setMana(before);

        mage.decreaseResource();

        assertEquals(after, mage.getMana(), "mana");
    }

    @ParameterizedTest
    @CsvSource({
            // mana, elapsed ms, mana after
            "5, 9000, 5",
            "2, 2299, 2",
            "2, 2300, 3"
    })
    void manaRegeneratesOverTime(int mana, long millis, int after) {
        Mage mage = new Mage(0, 0);
        mage.setMana(mana);

        mage.updateResource(millis);

        assertEquals(after, mage.getResource(), "mana");
    }

    @ParameterizedTest
    @CsvSource({
            // max mana, mana, hitbox
            " 5, 5, 13",
            " 5, 0, 13",
            "25, 5, 29"
    })
    void hitboxFollowsManaBarText(int maxMana, int mana, int hitbox) {
        Mage mage = new Mage(0, 0);
        mage.setMaxMana(maxMana);
        mage.setMana(mana);

        mage.updateResourceHitbox();

        assertEquals(hitbox, mage.getResourceHitbox(), "hitbox");
    }
}
