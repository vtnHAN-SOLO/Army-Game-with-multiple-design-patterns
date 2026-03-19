package org.example.Observer;

import org.example.Soldier.Soldier;

public interface BattleObserver {
    void onSoldierDeath(Soldier soldier);
}
