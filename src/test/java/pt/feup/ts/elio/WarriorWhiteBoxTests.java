package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.junit.jupiter.api.Assertions.*;

class WarriorWhiteBoxTests {

    @Test
    void hardnessReducesDamage() {
        Warrior warrior = new Warrior(0, 0);
        warrior.takeDamage(10);
        int expected = 111;
        assertEquals(expected, warrior.getHP(), "hp");
    }

    @Test
    void lifeStealHealsPartOfDamage() {
        Warrior warrior = new Warrior(0, 0);
        warrior.setHP(50);
        warrior.lifeSteal(100);
        int expected = 65;
        assertEquals(expected, warrior.getHP(), "hp");
    }

    @Test
    void warriorHasNoResource() {
        Warrior warrior = new Warrior(0, 0);
        warrior.decreaseResource();
        warrior.updateResource(1000);
        warrior.updateResourceHitbox();
        assertEquals(0, warrior.getResource(), "resource");
        assertEquals(0, warrior.getResourceHitbox(), "hitbox");
    }
}
