package org.example.Soldier;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.Shield;
import org.example.Soldier.Equipment.Sword;
import org.example.Visitor.SoldierVisitor;

public class ProxySoldier implements Soldier {
    private Soldier proxySoldier;
    private boolean hasShield = false;
    private boolean hasSword = false;

    public ProxySoldier(Soldier soldier) {
        this.proxySoldier = soldier;
    }

    @Override
    public int hit() {
        return proxySoldier.hit();
    }

    @Override
    public boolean wardOff(int strength) {
        return proxySoldier.wardOff(strength);
    }

    @Override
    public Soldier addShield() {
        if(this.hasShield) {
            throw new IllegalStateException("Soldier has already equipped shield!Soldier cannot equip second shield");
        }

        this.hasShield = true;
        this.proxySoldier = new Shield(proxySoldier);
        return this;
    }

    @Override
    public Soldier addSword() {
        if(this.hasSword) {
            throw new IllegalStateException("Soldier has already equipped sword!Soldier cannot equip second sword");
        }

        this.hasSword = true;
        this.proxySoldier = new Sword(proxySoldier);
        return this;
    }

    // for visitor pattern — transparent: delegate to inner
    @Override
    public void accept(SoldierVisitor visitor) {
        proxySoldier.accept(visitor);
    }

    // for observer pattern — transparent: delegate to inner
    @Override
    public String getName() {
        return proxySoldier.getName();
    }

    @Override
    public Era getEra() {
        return proxySoldier.getEra();
    }
}
