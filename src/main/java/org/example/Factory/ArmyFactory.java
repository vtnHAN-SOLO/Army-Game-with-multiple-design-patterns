package org.example.Factory;

import org.example.Soldier.Equipment.Equipment;
import org.example.Soldier.Soldier;

public interface ArmyFactory {
    Soldier createInfantryMan(String name);
    Soldier createHorseMan(String name);
    Equipment createWeapon1();   // (Sword / Rifle / LaserSword)
    Equipment createWeapon2();   // (Spear / Grenade / BioWeapon)
    Equipment createArmor();     // (Armor / SteelHelmet / NanoArmor)
}
