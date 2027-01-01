package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Random;
import org.junit.jupiter.api.AfterEach;
import pt.feup.ts.elio.model.LevelUpChoice;

import static org.junit.jupiter.api.Assertions.*;

class LevelUpChoiceWhiteBoxTests {

    private static Random fixed(int value) {
        return new Random() {
            @Override
            public int nextInt(int bound) {
                return value;
            }
        };
    }

    private static LevelUpChoice choice(LevelUpChoice.Rarity rarity, LevelUpChoice.LevelUpType type) {
        return new LevelUpChoice(1, rarity, type);
    }

    @AfterEach
    void restoreRandom() {
        choice(LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.HP).setRandom(new Random());
    }

    @ParameterizedTest
    @CsvSource({"0, COMMON", "57, COMMON", "58, UNCOMMON", "87, UNCOMMON", "88, RARE", "97, RARE", "98, LEGENDARY", "99, LEGENDARY"})
    void rollDecidesRarity(int roll, LevelUpChoice.Rarity rarity) {
        LevelUpChoice choice = choice(LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.HP);
        choice.setRandom(fixed(roll));

        assertEquals(rarity, choice.randomRarity(), "rarity");
    }

    @Test
    void randomChoiceUsesTheRolls() {
        choice(LevelUpChoice.Rarity.COMMON, LevelUpChoice.LevelUpType.HP).setRandom(fixed(1));

        LevelUpChoice choice = new LevelUpChoice(2);

        assertEquals(2, choice.getNumber(), "number");
        assertEquals(LevelUpChoice.Rarity.COMMON, choice.getRarity(), "rarity");
        assertEquals(LevelUpChoice.LevelUpType.DAMAGE, choice.getType(), "type");
    }

    @ParameterizedTest
    @CsvSource({"RARE, HP, true", "COMMON, HP, false", "RARE, XP, false"})
    void equalityUsesRarityAndType(LevelUpChoice.Rarity rarity, LevelUpChoice.LevelUpType type, boolean equal) {
        LevelUpChoice reference = choice(LevelUpChoice.Rarity.RARE, LevelUpChoice.LevelUpType.HP);

        assertEquals(equal, reference.equals(choice(rarity, type)), "equals");
    }

    @Test
    void equalsItselfButNotNullOrOtherTypes() {
        LevelUpChoice reference = choice(LevelUpChoice.Rarity.RARE, LevelUpChoice.LevelUpType.HP);

        assertTrue(reference.equals(reference), "itself");
        assertFalse(reference.equals(null), "null");
        assertFalse(reference.equals("choice"), "other type");
    }
}
