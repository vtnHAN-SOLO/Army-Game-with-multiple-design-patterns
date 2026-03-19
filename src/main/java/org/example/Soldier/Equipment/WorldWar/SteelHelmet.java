package org.example.Soldier.Equipment.WorldWar;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Soldier;

public class SteelHelmet extends EquipmentDecorator {
    private static final int HIT_BONUS = 2;
    private static final int WARD_BONUS = 18;
    private static final int DEFAULT_DURABILITY = 40;

    public SteelHelmet(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.WORLD_WAR);
    }

    @Override
    public int hit() {
        if (!wardOff(0)) {
            return 0;
        }

        if (useEquipment()) {
            System.out.println("Steel Helmet headbutt " + HIT_BONUS + " damage");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Steel Helmet dented can't attack!");
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        if (useEquipment()) {
            System.out.println("Steel Helmet deflect " + WARD_BONUS + " damage from " + strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Steel Helmet broken can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
