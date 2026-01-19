package characters;

/**
 * Concrete character left weapon-neutral so callers can assign strategies on
 * demand. Highlights that even creatures with no default weapon still reuse the
 * shared combat contract.
 */
public class Troll extends Character {

    @Override
    public void fight() {
        weaponBehaviour.useWeapon();
    }
}
