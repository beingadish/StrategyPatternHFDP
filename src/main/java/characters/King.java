package characters;

import weapons.SwordBehaviour;

/**
 * Concrete character that starts with a {@link SwordBehaviour} strategy.
 * Demonstrates how royalty can still swap weapons without changing class logic.
 */
public class King extends Character {

    public King() {
        weaponBehaviour = new SwordBehaviour();
    }

    @Override
    public void fight() {
        weaponBehaviour.useWeapon();
    }
}
