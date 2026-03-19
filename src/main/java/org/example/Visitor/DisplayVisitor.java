package org.example.Visitor;

import org.example.Soldier.InfantryMan;
import org.example.Soldier.HorseMan;
import org.example.Army.SoldierGroup;

public class DisplayVisitor implements SoldierVisitor {
    private int indentLevel = 0;

    private String indent() {
        return "  ".repeat(indentLevel);
    }

    @Override
    public void visit(InfantryMan infantryMan) {
        System.out.println(indent() + "├── [InfantryMan] hit=10, ward=19");
    }

    @Override
    public void visit(HorseMan horseMan) {
        System.out.println(indent() + "├── [HorseMan] hit=20, ward=10");
    }

    @Override
    public void visit(SoldierGroup group) {
        System.out.println(indent() + "┌── Group: " + group.getName()
                + " (members: " + group.getMembers().size() + ")");
        indentLevel++;
    }

    public void leaveGroup() {
        if (indentLevel > 0) {
            indentLevel--;
        }
    }
}
