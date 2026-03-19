package org.example.Soldier.Equipment;

import org.example.Factory.Era;
import org.example.Soldier.Soldier;
import org.example.Visitor.SoldierVisitor;

public abstract class EquipmentDecorator implements Soldier {
    protected Soldier soldier;
    protected int durability;
    protected Era era;

    public EquipmentDecorator(Soldier inner, int durability, Era era) {
        this.soldier = inner;
        this.durability = durability;
        this.era = era;
    }

    protected boolean useEquipment() {
        if(this.durability <= 0) {
            return false;
        }
        this.durability--;
        return true;
    }

    @Override
    public int hit() {
        return soldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        return soldier.wardOff(strength);
    }

    // delegate for soldier field -> Shield class and Sword class don't need to override
    @Override
    public Soldier addShield() {
        return soldier.addShield();
    }

    // delegate for soldier field -> Shield class and Sword class don't need to override
    @Override
    public Soldier addSword() {
        return soldier.addSword();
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
        return this.era;
    }
}
