package weapons;

/**
 * Concrete strategy encapsulating sword attacks. Shared by characters that
 * prefer balanced melee combat.
 */
public class SwordBehaviour implements WeaponBehaviour {

    @Override
    public void useWeapon() {
        System.out.println("Sword Cut");
    }
}
