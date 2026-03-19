package org.example.Visitor;

import org.example.Soldier.InfantryMan;
import org.example.Soldier.HorseMan;
import org.example.Army.SoldierGroup;

public class CountVisitor implements SoldierVisitor {
    private int infantryCount = 0;
    private int horseManCount = 0;

    @Override
    public void visit(InfantryMan infantryMan) {
        infantryCount++;
    }

    @Override
    public void visit(HorseMan horseMan) {
        horseManCount++;
    }

    @Override
    public void visit(SoldierGroup group) {
        // No count — children are visited recursively via SoldierGroup.accept()
    }

    public int getInfantryCount() {
        return infantryCount;
    }

    public int getHorseManCount() {
        return horseManCount;
    }

    public void printResult() {
        System.out.println("=== Army Count ===");
        System.out.println("InfantryMan: " + infantryCount);
        System.out.println("HorseMan:    " + horseManCount);
        System.out.println("Total:       " + (infantryCount + horseManCount));
    }
}
