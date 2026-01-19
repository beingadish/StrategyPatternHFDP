package weapons;

/**
 * Concrete strategy representing an axe attack. Selected by characters that
 * need heavy, close-range damage.
 */
public class AxeBehaviour implements WeaponBehaviour {

    @Override
    public void useWeapon() {
        System.out.println("Swinging Axe");
    }
}
