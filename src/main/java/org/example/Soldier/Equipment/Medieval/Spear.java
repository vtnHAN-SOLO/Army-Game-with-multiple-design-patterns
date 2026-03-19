package org.example.Soldier.Equipment.Medieval;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Soldier;

public class Spear extends EquipmentDecorator {
    private static final int HIT_BONUS = 35;
    private static final int WARD_BONUS = 8;
    private static final int DEFAULT_DURABILITY = 30;

    public Spear(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.MEDIEVAL);
    }

    @Override
    public int hit() {
        if (!wardOff(0)) {
            return 0;
        }

        if (useEquipment()) {
            System.out.println("Spear thrust " + HIT_BONUS + " damage");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Spear broken can't attack!");
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        if (useEquipment()) {
            System.out.println("Spear deflect " + WARD_BONUS + " damage from " + strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Spear broken can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
