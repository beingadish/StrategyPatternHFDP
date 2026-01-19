package characters;

import weapons.SwordBehaviour;

/**
 * Concrete character that begins with sword skills but can switch to any
 * {@code WeaponBehaviour} at runtime. Useful for showing how contexts remain
 * unchanged while strategies vary.
 */
public class Knight extends Character {

    public Knight() {
        weaponBehaviour = new SwordBehaviour();
    }

    @Override
    public void fight() {
        weaponBehaviour.useWeapon();
    }
}
