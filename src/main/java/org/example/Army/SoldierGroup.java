package org.example.Army;

import org.example.Factory.Era;

import org.example.Observer.BattleManager;
import org.example.Soldier.Equipment.Equipment;
import org.example.Soldier.Equipment.Shield;
import org.example.Soldier.Equipment.Sword;
import org.example.Soldier.GeneralProxySoldier;
import org.example.Soldier.Soldier;
import org.example.Visitor.DisplayVisitor;
import org.example.Visitor.SoldierVisitor;

import java.util.ArrayList;
import java.util.List;

public class SoldierGroup implements Soldier {
    private String name;
    private List<Soldier> members;

    public SoldierGroup(String name) {
        this.name = name;
        this.members = new ArrayList<>();
    }

    public void add(Soldier soldier) {
        if(soldier.wardOff(0)) {
            this.members.add(soldier);
        }
        else {
            System.out.println("Soldier is dead! Cannot add to the group!");
        }
    }

    private void removeDeadSoldiers() {
        this.members.removeIf(
                member -> !member.wardOff(0)
        );
    }

    public void remove(Soldier soldier) {
        this.members.remove(soldier);
    }

    public String getName() {
        return this.name;
    }

    @Override
    public Era getEra() {
        // SoldierGroup doesn't belong to a specific era
        // Return the era of the first member, or null if empty
        if (!members.isEmpty()) {
            return members.get(0).getEra();
        }
        return null;
    }

    public List<Soldier> getMembers() {
        return this.members;
    }

    @Override
    public int hit() {
        int totalDamage = 0;
        for (Soldier member : this.members) {
            totalDamage += member.hit();
        }
        return totalDamage;
    }

    @Override
    public boolean wardOff(int strength) {
        int memberCount = members.size();
        if(memberCount == 0) {
            return false;
        }
        if(strength <= 0) {
            return true;
        }

        int sharePerMember = strength / memberCount;
        for(Soldier member: this.members) {
            boolean alive = member.wardOff(sharePerMember);
            if(!alive) {
                // notify observers about the death
                BattleManager.getInstance().notifyDeath(member);
            }
        }
        removeDeadSoldiers();

        return !members.isEmpty();
    }

    public Soldier addEquipment(Equipment equipment) {
        List<Soldier> updatedMembers = new ArrayList<>();

        for(Soldier member: this.members) {
            if(member instanceof GeneralProxySoldier) {
                ((GeneralProxySoldier) member).addEquipment(equipment);
                updatedMembers.add(member);
            }
            else if(member instanceof SoldierGroup) {
                ((SoldierGroup) member).addEquipment(equipment);
                updatedMembers.add(member);
            }
            else {
                GeneralProxySoldier proxyMember = new GeneralProxySoldier(member);
                proxyMember.addEquipment(equipment);
                updatedMembers.add(proxyMember);
            }
        }

        this.members = updatedMembers;
        return this;
    }

    @Override
    public Soldier addShield() {
        return this.addEquipment(Shield::new);
    }

    @Override
    public Soldier addSword() {
        return this.addEquipment(Sword::new);
    }

    // for visitor pattern
    @Override
    public void accept(SoldierVisitor visitor) {
        visitor.visit(this);
        for (Soldier member : members) {
            member.accept(visitor);
        }
        if (visitor instanceof DisplayVisitor) {
            ((DisplayVisitor) visitor).leaveGroup();
        }
    }
}
