package org.example.Soldier.Equipment.Medieval;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Soldier;

public class Armor extends EquipmentDecorator {
    private static final int HIT_BONUS = 3;
    private static final int WARD_BONUS = 25;
    private static final int DEFAULT_DURABILITY = 60;

    public Armor(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.MEDIEVAL);
    }

    @Override
    public int hit() {
        if (!wardOff(0)) {
            return 0;
        }

        if (useEquipment()) {
            System.out.println("Armor slam " + HIT_BONUS + " damage");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Armor broken can't attack!");
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        if (useEquipment()) {
            System.out.println("Armor absorb " + WARD_BONUS + " damage from " + strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Armor broken can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
