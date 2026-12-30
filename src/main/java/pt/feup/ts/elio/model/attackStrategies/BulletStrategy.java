package pt.feup.ts.elio.model.attackStrategies;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.hero.Hero;

public class BulletStrategy extends RangedStrategy {
    private final double COOLDOWN = 0.1;
    @Override
    public void attack(Hero hero, Arena arena) {

        double elapsedTime = (arena.getTimePlayed() - hero.getLastAttackTime()) / 1000.0;

        int bulletProjectileSpeed = 20;
        String bulletProjectileColor = "#FFFF00"; //yellow

        if(elapsedTime > COOLDOWN && hero.getResource() > 0 && !((Gunman)hero).isReloading()) {
            System.out.println(elapsedTime);
            System.out.println(COOLDOWN);
            shoot(hero, arena, bulletProjectileSpeed, bulletProjectileColor, "•", hero.getDamage());
            hero.decreaseResource();
            hero.setLastAttackTime(arena.getTimePlayed());
        }
    }
}
