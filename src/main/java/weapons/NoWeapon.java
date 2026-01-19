package weapons;

/**
 * Null-object style strategy used when a character has nothing equipped.
 * Ensures the call chain remains safe without special-case checks.
 */
public class NoWeapon implements WeaponBehaviour {

    @Override
    public void useWeapon() {
        System.out.println("<< NO WEAPON >>");
    }
}
