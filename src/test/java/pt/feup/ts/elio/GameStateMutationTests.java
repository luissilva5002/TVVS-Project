package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.state.GameState;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GameStateMutationTests {
    @Test
    void updateRefreshesTheHud() {
        Arena arena = mock(Arena.class);
        when(arena.getHero()).thenReturn(new Gunman(10, 10));
        try (MockedConstruction<HUD> huds = mockConstruction(HUD.class)) {
            GameState state = new GameState(arena);

            state.update(16);

            verify(huds.constructed().get(0)).update(arena);
        }
    }
}
