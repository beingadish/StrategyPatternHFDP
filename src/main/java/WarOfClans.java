import characters.*;
import characters.Character;
import weapons.BowAndArrowBehaviour;

/**
 * Console driver that wires characters with weapons to show the Strategy pattern in motion.
 * It treats {@link Character} uniformly while swapping {@code WeaponBehaviour} instances at runtime.
 */
public class WarOfClans {
    /**
     * Creates characters, shows their default weapons, then swaps one weapon to demonstrate runtime flexibility.
     */
    public static void main(String[] args) {
        var king = new King();
        var queen = new Queen();
        var knight = new Knight();
        var troll = new Troll();

        king.fight();
        queen.fight();
        knight.fight();
        knight.setWeapon(new BowAndArrowBehaviour());
        knight.fight();
        troll.fight();
    }
}
