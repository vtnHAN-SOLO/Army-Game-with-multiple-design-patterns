package org.example.Observer;

import org.example.Soldier.Soldier;

import java.util.ArrayList;
import java.util.List;

public class BattleManager {
    // Singleton
    private static BattleManager instance;

    private final List<BattleObserver> observers = new ArrayList<>();

    private BattleManager() {
    }

    public static BattleManager getInstance() {
        if (instance == null) {
            instance = new BattleManager();
        }
        return instance;
    }

    // Observer management
    public void addObserver(BattleObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(BattleObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers when a soldier dies
    public void notifyDeath(Soldier soldier) {
        for (BattleObserver observer : observers) {
            observer.onSoldierDeath(soldier);
        }
    }
}
