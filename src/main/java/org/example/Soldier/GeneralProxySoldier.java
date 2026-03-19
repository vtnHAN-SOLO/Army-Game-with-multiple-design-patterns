package org.example.Soldier;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.Equipment;
import org.example.Soldier.Equipment.EquipmentDecorator;
import org.example.Soldier.Equipment.Shield;
import org.example.Soldier.Equipment.Sword;
import org.example.Visitor.SoldierVisitor;

import java.util.HashMap;
import java.util.Map;



public class GeneralProxySoldier implements Soldier {
    private Soldier soldier;
    private final Map<Class<?>, Boolean> equippedItems = new HashMap<Class<?>, Boolean>();

    public GeneralProxySoldier(Soldier soldier) {
        this.soldier = soldier;
    }

    public GeneralProxySoldier addEquipment(Equipment equipment) {
        Soldier equipped = equipment.applyTo(this.soldier);

        if (equipped instanceof EquipmentDecorator) {
            Era equipEra = ((EquipmentDecorator) equipped).getEra();
            Era soldierEra = this.soldier.getEra();
            if (equipEra != soldierEra) {
                throw new IllegalArgumentException(
                    "Cannot equip " + equipEra + " equipment on " + soldierEra + " soldier!"
                );
            }
        }

        Class<?> equipmentClass = equipped.getClass();

        if(this.equippedItems.getOrDefault(equipmentClass, false)) {
            throw new IllegalArgumentException("Soldier has already equipped " + equipmentClass + "!");
        }

        this.equippedItems.put(equipmentClass, true);
        this.soldier = equipped;

        return this;
    }

    @Override
    public int hit() {
        return this.soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        return this.soldier.wardOff(strength);
    }

    @Override
    public Soldier addShield() {
        return addEquipment(Shield::new);
    }

    @Override
    public Soldier addSword() {
        return addEquipment(Sword::new);
    }

    // for visitor pattern — transparent: delegate to inner soldier
    @Override
    public void accept(SoldierVisitor visitor) {
        soldier.accept(visitor);
    }

    // for observer pattern — transparent: delegate to inner soldier
    @Override
    public String getName() {
        return soldier.getName();
    }

    @Override
    public Era getEra() {
        return soldier.getEra();
    }
}
