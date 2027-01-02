package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.util.List;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.LevelUpChoice;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.state.LevelUpState;
import pt.feup.ts.elio.controller.LevelUpController;
import pt.feup.ts.elio.view.LevelUpViewer;

import static org.junit.jupiter.api.Assertions.*;

class LevelUpStateWhiteBoxTests {

    @Test
    void offersThreeDifferentUpgrades() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        LevelUpState state = new LevelUpState(menu, arena, 1);
        List<LevelUpChoice> options = state.getOptions();
        assertEquals(List.of(1, 2, 3), options.stream().map(LevelUpChoice::getNumber).toList(), "numbers");
        assertFalse(options.get(0).equals(options.get(1)), "first and second");
        assertFalse(options.get(0).equals(options.get(2)), "first and third");
        assertFalse(options.get(1).equals(options.get(2)), "second and third");
    }

    @Test
    void wiresItsControllerAndViewer() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        LevelUpState state = new LevelUpState(menu, arena, 1);
        assertInstanceOf(LevelUpController.class, state.getController(), "controller");
        assertInstanceOf(LevelUpViewer.class, state.getViewer(), "viewer");
    }
}
