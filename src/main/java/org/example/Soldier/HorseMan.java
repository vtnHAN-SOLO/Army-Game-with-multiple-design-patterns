package org.example.Soldier;

import org.example.Factory.Era;
import org.example.Soldier.Equipment.Shield;
import org.example.Soldier.Equipment.Sword;
import org.example.Visitor.SoldierVisitor;

public class HorseMan implements Soldier {
    private static final int HIT_BONUS = 20;
    private static final int WARD_BONUS = 10;
    private int health = 150;
    private String name;
    private Era era;

    public HorseMan() {
        this.name = "HorseMan";
        this.era = Era.MEDIEVAL;
    }

    public HorseMan(String name) {
        this.name = name;
        this.era = Era.MEDIEVAL;
    }

    public HorseMan(String name, Era era) {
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

    // for decorator
    @Override
    public int hit() {
        if(health > 0) {
            System.out.println("attack with bare force of " + HIT_BONUS + " damage");
            return HIT_BONUS;
        }
        return 0;
    }

    @Override
    public boolean wardOff(int strength) {
        if(strength > WARD_BONUS) {
            System.out.println("ward off " + WARD_BONUS + " damage with bare force from " + strength + " damage received");
            health -= strength - WARD_BONUS;
        }
        return health > 0;
    }


    @Override
    public Soldier addShield() {
        return new Shield(this);
    }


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
