package org.example.Soldier.Equipment;

import org.example.Factory.Era;
import org.example.Soldier.Soldier;

public class Shield extends EquipmentDecorator{
    private static final int HIT_BONUS = 5;
    private static final int WARD_BONUS = 20;
    private static final int DEFAULT_DURABILITY = 50;

    public Shield(Soldier inner) {
        super(inner, DEFAULT_DURABILITY, Era.MEDIEVAL);
    }

    @Override
    public int hit() {
        if(!wardOff(0)) {
            return 0;
        }

        if(useEquipment()) {
            System.out.println("shield bash "+HIT_BONUS+" damage");
            return soldier.hit() + HIT_BONUS;
        }

        System.out.println("Shield broken can't attack!");
        return soldier.hit();
    }

    // don't need to check health; it will minus all the strength given
    // (can test if a soldier is alive with strength = 0, which will be useful for Army creation),
    @Override
    public boolean wardOff(int strength) {
        if(useEquipment()) {
            System.out.println("shield ward off " + WARD_BONUS + " damage from " +   strength + " damage received");
            return soldier.wardOff(strength - WARD_BONUS);
        }
        System.out.println("Shield broken can't ward off attack!");
        return soldier.wardOff(strength);
    }
}
