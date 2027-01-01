package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.attackStrategies.ProjectilePool;

import static org.junit.jupiter.api.Assertions.*;

class ProjectilePoolWhiteBoxTests {

    @Test
    void releasedProjectileIsReused() {
        ProjectilePool pool = new ProjectilePool();
        Projectile first = pool.getProjectile();
        pool.releaseProjectile(first);

        assertSame(first, pool.getProjectile(), "reused");
    }

    @Test
    void emptyPoolCreatesProjectiles() {
        ProjectilePool pool = new ProjectilePool();

        assertNotSame(pool.getProjectile(), pool.getProjectile(), "new instances");
    }
}
