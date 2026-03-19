package org.example.Soldier.Equipment.WorldWar;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Soldier;

public class Rifle extends EquipmentDecorator {
    private static final int HIT_BONUS = 80;
    private static final int WARD_BONUS = 3;
    private static final int DEFAULT_DURABILITY = 15;

    public Rifle(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.WORLD_WAR);
    }

    @Override
    public int hit() {
        if (!wardOff(0)) {
            return 0;
        }

        if (useEquipment()) {
            System.out.println("Rifle shot " + HIT_BONUS + " damage");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Rifle jammed can't shoot!");
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        if (useEquipment()) {
            System.out.println("Rifle butt block " + WARD_BONUS + " damage from " + strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Rifle broken can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
