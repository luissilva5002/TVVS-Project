package pt.feup.ts.elio.model.attackStrategies;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Hero;

public interface AttackStrategy {
    void attack(Hero hero, Arena arena);
}
