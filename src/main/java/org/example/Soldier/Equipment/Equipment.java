package org.example.Soldier.Equipment;

import org.example.Soldier.Soldier;

@FunctionalInterface
public interface Equipment{
    Soldier applyTo(Soldier soldier);
}
