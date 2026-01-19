package characters;

import weapons.KnifeBehaviour;

/**
 * Concrete character starting with a {@link KnifeBehaviour} strategy. Used to
 * show that behavior changes come from weapon implementations, not from the
 * character itself.
 */
public class Queen extends Character {

    public Queen() {
        weaponBehaviour = new KnifeBehaviour();
    }

    @Override
    public void fight() {
        weaponBehaviour.useWeapon();
    }
}
