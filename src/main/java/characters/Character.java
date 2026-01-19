package characters;

import weapons.NoWeapon;
import weapons.WeaponBehaviour;

/**
 * Base participant in the game world that delegates combat to a pluggable
 * {@link WeaponBehaviour} strategy. All concrete characters share this contract
 * and can change weapons without altering their own code.
 */
public abstract class Character {

    WeaponBehaviour weaponBehaviour;

    /**
     * Default constructor assigns a harmless placeholder weapon so calls to
     * fight remain safe.
     */
    public Character() {
        weaponBehaviour = new NoWeapon();
    }

    /**
     * Triggers the current weapon to perform its attack.
     */
    public abstract void fight();

    /**
     * Injects a new {@link WeaponBehaviour} strategy at runtime. This is the
     * key extension point that keeps character classes closed for modification.
     */
    public void setWeapon(WeaponBehaviour weaponBehaviour) {
        this.weaponBehaviour = weaponBehaviour;
    }
}
