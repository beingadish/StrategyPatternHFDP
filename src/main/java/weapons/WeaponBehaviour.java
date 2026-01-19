package weapons;

/**
 * Strategy interface defining how a weapon performs an attack. Characters
 * delegate combat to implementations of this contract.
 */
public interface WeaponBehaviour {

    /**
     * Executes the weapon-specific attack action.
     */
    void useWeapon();
}
