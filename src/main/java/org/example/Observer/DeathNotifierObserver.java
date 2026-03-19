package org.example.Observer;

import org.example.Soldier.Soldier;

public class DeathNotifierObserver implements BattleObserver {
    private static DeathNotifierObserver instance;

    private DeathNotifierObserver() {
    }

    public static DeathNotifierObserver getInstance() {
        if (instance == null) {
            instance = new DeathNotifierObserver();
        }
        return instance;
    }

    @Override
    public void onSoldierDeath(Soldier soldier) {
        String name = soldier.getName();
        System.out.println("[DeathNotifier] Soldier \"" + name + "\" has fallen in battle!");
        System.out.println("[DeathNotifier] Sending condolence email to friends of \"" + name + "\"...");
    }
}
