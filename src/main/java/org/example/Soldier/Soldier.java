package org.example.Soldier;

import org.example.Factory.Era;
import org.example.Visitor.SoldierVisitor;

public interface Soldier {
    // for decorator pattern
    int hit();
    boolean wardOff(int strength);

    // for proxy pattern
    Soldier addShield();
    Soldier addSword();

    // for visitor pattern
    void accept(SoldierVisitor visitor);

    // for observer pattern (soldier identification)
    String getName();

    // for abstract factory pattern (era enforcement)
    Era getEra();
}
