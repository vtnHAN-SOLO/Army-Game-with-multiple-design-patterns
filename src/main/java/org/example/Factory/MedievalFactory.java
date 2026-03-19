package org.example.Factory;

import org.example.Soldier.Equipment.Equipment;
import org.example.Soldier.Equipment.Sword;
import org.example.Soldier.Equipment.Medieval.Spear;
import org.example.Soldier.Equipment.Medieval.Armor;
import org.example.Soldier.GeneralProxySoldier;
import org.example.Soldier.HorseMan;
import org.example.Soldier.InfantryMan;
import org.example.Soldier.Soldier;

public class MedievalFactory implements ArmyFactory {

    @Override
    public Soldier createInfantryMan(String name) {
        return new GeneralProxySoldier(new InfantryMan(name, Era.MEDIEVAL));
    }

    @Override
    public Soldier createHorseMan(String name) {
        return new GeneralProxySoldier(new HorseMan(name, Era.MEDIEVAL));
    }

    @Override
    public Equipment createWeapon1() {
        return Sword::new;
    }

    @Override
    public Equipment createWeapon2() {
        return Spear::new;
    }

    @Override
    public Equipment createArmor() {
        return Armor::new;
    }
}
