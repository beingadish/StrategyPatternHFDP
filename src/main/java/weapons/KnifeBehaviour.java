package weapons;

/**
 * Concrete strategy for short-range knife attacks. Keeps the attack logic
 * isolated from character classes.
 */
public class KnifeBehaviour implements WeaponBehaviour {

    @Override
    public void useWeapon() {
        System.out.println("Knife Cut");
    }
}
