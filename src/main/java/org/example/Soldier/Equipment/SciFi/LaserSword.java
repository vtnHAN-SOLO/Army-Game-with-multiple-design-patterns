package org.example.Soldier.Equipment.SciFi;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Soldier;

public class LaserSword extends EquipmentDecorator {
    private static final int HIT_BONUS = 90;
    private static final int WARD_BONUS = 15;
    private static final int DEFAULT_DURABILITY = 100;

    public LaserSword(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.SCIENCE_FICTION);
    }

    @Override
    public int hit() {
        if (!wardOff(0)) {
            return 0;
        }

        if (useEquipment()) {
            System.out.println("Laser Sword slash " + HIT_BONUS + " damage!");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Laser Sword out of energy!");
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        if (useEquipment()) {
            System.out.println("Laser Sword deflect " + WARD_BONUS + " damage from " + strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Laser Sword out of energy, can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
