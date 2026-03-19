package org.example.Factory;

import org.example.Soldier.Equipment.Equipment;
import org.example.Soldier.Equipment.SciFi.LaserSword;
import org.example.Soldier.Equipment.SciFi.BioWeapon;
import org.example.Soldier.Equipment.SciFi.NanoArmor;
import org.example.Soldier.GeneralProxySoldier;
import org.example.Soldier.HorseMan;
import org.example.Soldier.InfantryMan;
import org.example.Soldier.Soldier;

public class ScienceFictionFactory implements ArmyFactory {

    @Override
    public Soldier createInfantryMan(String name) {
        return new GeneralProxySoldier(new InfantryMan(name, Era.SCIENCE_FICTION));
    }

    @Override
    public Soldier createHorseMan(String name) {
        return new GeneralProxySoldier(new HorseMan(name, Era.SCIENCE_FICTION));
    }

    @Override
    public Equipment createWeapon1() {
        return LaserSword::new;
    }

    @Override
    public Equipment createWeapon2() {
        return BioWeapon::new;
    }

    @Override
    public Equipment createArmor() {
        return NanoArmor::new;
    }
}
