package org.example.Factory;

import org.example.Soldier.Equipment.Equipment;
import org.example.Soldier.Equipment.WorldWar.Rifle;
import org.example.Soldier.Equipment.WorldWar.Grenade;
import org.example.Soldier.Equipment.WorldWar.SteelHelmet;
import org.example.Soldier.GeneralProxySoldier;
import org.example.Soldier.HorseMan;
import org.example.Soldier.InfantryMan;
import org.example.Soldier.Soldier;

public class WorldWarFactory implements ArmyFactory {

    @Override
    public Soldier createInfantryMan(String name) {
        return new GeneralProxySoldier(new InfantryMan(name, Era.WORLD_WAR));
    }

    @Override
    public Soldier createHorseMan(String name) {
        return new GeneralProxySoldier(new HorseMan(name, Era.WORLD_WAR));
    }

    @Override
    public Equipment createWeapon1() {
        return Rifle::new;
    }

    @Override
    public Equipment createWeapon2() {
        return Grenade::new;
    }

    @Override
    public Equipment createArmor() {
        return SteelHelmet::new;
    }
}
