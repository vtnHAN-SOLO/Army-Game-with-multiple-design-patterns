package org.example.Soldier.Equipment;

import org.example.Factory.Era;
import org.example.Soldier.Soldier;

public class Gun extends EquipmentDecorator {
    private static final int HIT_BONUS = 110;
    private static final int WARD_BONUS = 2;
    private static final int DEFAULT_DURABILITY = 5; // 5 shot like Requiem Revolver in Resident Evil 9

    public Gun(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.WORLD_WAR);
    }

    @Override
    public int hit() {
        if(!wardOff(0)) {
            return 0;
        }

        if(useEquipment()) {
            System.out.println("Kaboom! Begone my enemies");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Gun broken! Cannot shoot");
        return soldier.hit();
    }

    // don't need to check health; it will minus all the strength given
    // (can test if a soldier is alive with strength = 0, which will be useful for Army creation),
    @Override
    public boolean wardOff(int strength) {
        if(useEquipment()) {
            System.out.println("Gun ward off " + WARD_BONUS + " damage from " +   strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Gun broken can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
