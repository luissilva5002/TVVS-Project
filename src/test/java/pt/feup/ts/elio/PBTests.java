package pt.feup.ts.elio;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

class PBTests {

    @Property
    void verticalMovesCancelOut(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);

        position.moveUp();
        position.moveDown();

        assertEquals(new Position(x, y), position, "up then down");
    }

    @Property
    void horizontalMovesCancelOut(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);

        position.moveLeft();
        position.moveRight();

        assertEquals(new Position(x, y), position, "left then right");
    }

    @Property
    void verticalNeighborsDifferByOneOnY(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);

        assertEquals(new Position(x, y - 1), position.getNeighbor(Hero.Direction.UP), "up");
        assertEquals(new Position(x, y + 1), position.getNeighbor(Hero.Direction.DOWN), "down");
    }

    @Property
    void horizontalNeighborsDifferByOneOnX(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);

        assertEquals(new Position(x - 1, y), position.getNeighbor(Hero.Direction.LEFT), "left");
        assertEquals(new Position(x + 1, y), position.getNeighbor(Hero.Direction.RIGHT), "right");
    }

    @Property
    void noDirectionHasNoNeighbor(@ForAll int x, @ForAll int y) {
        assertNull(new Position(x, y).getNeighbor(Hero.Direction.NONE), "none");
    }

    @Property
    void equalityMatchesCoordinates(@ForAll @IntRange(min = -2, max = 2) int x1,
                                    @ForAll @IntRange(min = -2, max = 2) int y1,
                                    @ForAll @IntRange(min = -2, max = 2) int x2,
                                    @ForAll @IntRange(min = -2, max = 2) int y2) {
        boolean sameCoordinates = x1 == x2 && y1 == y2;

        assertEquals(sameCoordinates, new Position(x1, y1).equals(new Position(x2, y2)), "equals");
    }

    @Property
    void positionNeverEqualsNullOrAnotherType(@ForAll int x, @ForAll int y) {
        Position position = new Position(x, y);

        assertFalse(position.equals(null), "null");
        assertFalse(position.equals("position"), "another type");
    }

    @Property
    void copyIsIndependentOfOriginal(@ForAll int x, @ForAll int y) {
        Position original = new Position(x, y);
        Position copy = new Position(original);

        copy.moveRight();

        assertEquals(new Position(x, y), original, "original");
    }
}
