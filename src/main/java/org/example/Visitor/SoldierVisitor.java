package org.example.Visitor;

import org.example.Soldier.InfantryMan;
import org.example.Soldier.HorseMan;
import org.example.Army.SoldierGroup;

public interface SoldierVisitor {
    void visit(InfantryMan infantryMan);
    void visit(HorseMan horseMan);
    void visit(SoldierGroup group);
}
