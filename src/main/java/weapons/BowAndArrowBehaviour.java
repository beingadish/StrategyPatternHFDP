package weapons;

/**
 * Concrete strategy for ranged combat using a bow and arrow. Useful to
 * demonstrate swapping from melee to distance attacks at runtime.
 */
public class BowAndArrowBehaviour implements WeaponBehaviour {

    @Override
    public void useWeapon() {
        System.out.println("Shooting Arrow");
    }
}
