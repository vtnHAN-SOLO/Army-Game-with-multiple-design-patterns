package org.example.Soldier.Equipment.SciFi;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Soldier;

public class BioWeapon extends EquipmentDecorator {
    private static final int HIT_BONUS = 150;
    private static final int WARD_BONUS = 0;
    private static final int DEFAULT_DURABILITY = 2;

    public BioWeapon(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.SCIENCE_FICTION);
    }

    @Override
    public int hit() {
        if (!wardOff(0)) {
            return 0;
        }

        if (useEquipment()) {
            System.out.println("Bio Weapon toxic blast " + HIT_BONUS + " damage!");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Bio Weapon depleted!");
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        if (useEquipment()) {
            System.out.println("Bio Weapon toxic shield " + WARD_BONUS + " damage from " + strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Bio Weapon depleted, can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
