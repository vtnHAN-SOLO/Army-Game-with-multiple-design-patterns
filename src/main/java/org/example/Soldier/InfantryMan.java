package org.example.Soldier;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.Shield;
import org.example.Soldier.Equipment.Sword;
import org.example.Visitor.SoldierVisitor;

public class InfantryMan implements Soldier {
    private static final int HIT_BONUS = 10;
    private static final int WARD_BONUS = 19;
    private int health = 100;
    private String name;
    private Era era;

    public InfantryMan() {
        this.name = "InfantryMan";
        this.era = Era.MEDIEVAL;
    }

    public InfantryMan(String name) {
        this.name = name;
        this.era = Era.MEDIEVAL;
    }

    public InfantryMan(String name, Era era) {
        this.name = name;
        this.era = era;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public Era getEra() {
        return this.era;
    }

    // for decorator pattern
    @Override
    public int hit() {
        if(health > 0) {
            System.out.println("attack with bare force of " + HIT_BONUS + " damage");
            return HIT_BONUS;
        }
        return 0;
    }

    // for decorator pattern
    @Override
    public boolean wardOff(int strength) {
        if(strength > WARD_BONUS) {
            System.out.println("ward off " + WARD_BONUS + " damage with bare force from " + strength + " damage received");
            health -= strength - WARD_BONUS;
        }
        return health > 0;
    }

    // for proxy pattern
    @Override
    public Soldier addShield() {
        return new Shield(this);
    }

    // for proxy pattern
    @Override
    public Soldier addSword() {
        return new Sword(this);
    }

    // for visitor pattern
    @Override
    public void accept(SoldierVisitor visitor) {
        visitor.visit(this);
    }
}
