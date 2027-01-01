package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Menu;

import static org.junit.jupiter.api.Assertions.*;

class MenuWhiteBoxTests {

    @Test
    void keepsItsSettings() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        assertEquals("#000000", menu.getBackgroundColor(), "background");
        assertEquals("#FFFFFF", menu.getTextColor(), "text");
        assertEquals(100, menu.getWidth(), "width");
        assertEquals(25, menu.getHeight(), "height");
    }

    @Test
    void colorsCanChange() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        menu.setBackgroundColor("#111111");
        menu.setTextColor("#222222");
        assertEquals("#111111", menu.getBackgroundColor(), "background");
        assertEquals("#222222", menu.getTextColor(), "text");
    }

    @Test
    void blinkingCanBeToggled() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        assertFalse(menu.isBlinking(), "initially");
        menu.setBlinking(true);
        assertTrue(menu.isBlinking(), "after");
    }
}
