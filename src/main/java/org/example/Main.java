package org.example;

import org.example.Army.SoldierGroup;
import org.example.Observer.BattleManager;
import org.example.Observer.DeathCountObserver;
import org.example.Observer.DeathNotifierObserver;
import org.example.Factory.ArmyFactory;
import org.example.Factory.MedievalFactory;
import org.example.Factory.WorldWarFactory;
import org.example.Factory.ScienceFictionFactory;
import org.example.Soldier.*;
import org.example.Soldier.Equipment.Gun;
import org.example.Soldier.Equipment.Shield;
import org.example.Soldier.Equipment.Sword;
import org.example.Visitor.CountVisitor;
import org.example.Visitor.DisplayVisitor;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
//        System.out.println("battle with randomize turns");
//
//        Soldier infantry = new Shield(new Sword(new InfantryMan()));
//        Soldier horse = new Shield(new Sword(new HorseMan()));
//
//        Soldier saber = new ProxySoldier(new InfantryMan());
//        saber.addShield().addSword();
////        saber.addSword();   // throw IllegalStateException
//
//        Soldier rider = new ProxySoldier(new HorseMan());
//        rider.addShield().addSword();
////        rider.addShield();   // throw IllegalStateException
//
//        GeneralProxySoldier berserker = new GeneralProxySoldier(new HorseMan());
//        berserker.addEquipment(Sword::new);
////        berserker.addEquipment(Sword::new);    // throw IllegalStateException
//        berserker.addEquipment(Gun::new).addEquipment(Shield::new);
//
//
//        Random random = new Random();
//
//        boolean flag = true;
//        int damage = 0;
//        int randomNumber = 0;
//
//        while(flag) {
//            randomNumber = random.nextInt(2);
//            if (randomNumber == 0) {
//                System.out.println("===============================");
//                damage = infantry.hit();
//                System.out.println("infantryman attack with " + damage + " damages");
//                flag = horse.wardOff(damage);
//                if(!flag) {
//                    System.out.println("horseman lose");
//                }
//            }
//            else {
//                System.out.println("===============================");
//                damage = horse.hit();
//                System.out.println("horseman attack with " + damage + " damages");
//                flag = infantry.wardOff(damage);
//
//                if(!flag) {
//                    System.out.println("infantryman lose");
//                }
//            }
//        }

// ============================================
// Section 2: Composite + Visitor Demo
// ============================================

        System.out.println("\n\n========== SECTION 2: COMPOSITE + VISITOR ==========\n");

// --- 2.1 Composite Pattern ---

// Create individual soldiers
        Soldier infantry1 = new GeneralProxySoldier(new InfantryMan());
        ((GeneralProxySoldier) infantry1).addEquipment(Shield::new).addEquipment(Sword::new);

        Soldier infantry2 = new GeneralProxySoldier(new InfantryMan());
        ((GeneralProxySoldier) infantry2).addEquipment(Sword::new);

        Soldier horse1 = new GeneralProxySoldier(new HorseMan());
        ((GeneralProxySoldier) horse1).addEquipment(Shield::new);

        Soldier horse2 = new GeneralProxySoldier(new HorseMan());
        ((GeneralProxySoldier) horse2).addEquipment(Sword::new).addEquipment(Shield::new);

// Create groups
        SoldierGroup frontLine = new SoldierGroup("Front Line");
        frontLine.add(infantry1);
        frontLine.add(infantry2);

        SoldierGroup cavalry = new SoldierGroup("Cavalry");
        cavalry.add(horse1);
        cavalry.add(horse2);

// Create army (group of groups → recursive composition)
        SoldierGroup army = new SoldierGroup("Red Army");
        army.add(frontLine);
        army.add(cavalry);

// Test hit() – should sum all members
        System.out.println("--- Army hit() ---");
        int armyDamage = army.hit();
        System.out.println("Total army damage: " + armyDamage);

// Test wardOff() – divide equally
        System.out.println("\n--- Army wardOff(100) ---");
        boolean armyAlive = army.wardOff(100);
        System.out.println("Army alive: " + armyAlive);

// Test addEquipment on group
        SoldierGroup newGroup = new SoldierGroup("Recruits");
        newGroup.add(new InfantryMan());
        newGroup.add(new HorseMan());
        newGroup.addEquipment(Shield::new);   // equips ALL recruits with shield
        System.out.println("\n--- Recruits (equipped with shield) hit() ---");
        System.out.println("Recruits damage: " + newGroup.hit());

// --- 2.2 Visitor Pattern ---

        System.out.println("\n--- DisplayVisitor ---");
        DisplayVisitor display = new DisplayVisitor();
        army.accept(display);

        System.out.println("\n--- CountVisitor ---");
        CountVisitor counter = new CountVisitor();
        army.accept(counter);
        counter.printResult();

// ============================================
// Section 3: Observer + Singleton Demo
// ============================================

        System.out.println("\n\n========== SECTION 3: OBSERVER + SINGLETON ==========\n");

// --- 3.1 + 3.2: Observer + Singleton ---

// Register singleton observers with singleton BattleManager
        BattleManager manager = BattleManager.getInstance();
        manager.addObserver(DeathCountObserver.getInstance());
        manager.addObserver(DeathNotifierObserver.getInstance());

// Verify Singleton: same instance
        System.out.println("--- Singleton Verification ---");
        System.out.println("BattleManager same instance? "
                + (BattleManager.getInstance() == manager));
        System.out.println("DeathCountObserver same instance? "
                + (DeathCountObserver.getInstance() == DeathCountObserver.getInstance()));
        System.out.println("DeathNotifierObserver same instance? "
                + (DeathNotifierObserver.getInstance() == DeathNotifierObserver.getInstance()));

// Create two opposing armies with named soldiers
        SoldierGroup blueArmy = new SoldierGroup("Blue Army");
        blueArmy.add(new GeneralProxySoldier(new InfantryMan("Blue-Archer")));
        blueArmy.add(new GeneralProxySoldier(new InfantryMan("Blue-Swordsman")));
        blueArmy.add(new GeneralProxySoldier(new HorseMan("Blue-Knight")));

        SoldierGroup redArmy = new SoldierGroup("Red Army");
        redArmy.add(new GeneralProxySoldier(new InfantryMan("Red-Spearman")));
        redArmy.add(new GeneralProxySoldier(new HorseMan("Red-Cavalry")));

// Equip soldiers
        blueArmy.addEquipment(Shield::new);
        redArmy.addEquipment(Sword::new);

// Display armies before battle
        System.out.println("\n--- Armies Before Battle ---");
        DisplayVisitor displayBefore = new DisplayVisitor();
        System.out.println("Blue Army:");
        blueArmy.accept(displayBefore);
        System.out.println("\nRed Army:");
        DisplayVisitor displayBefore2 = new DisplayVisitor();
        redArmy.accept(displayBefore2);

// Battle: alternate attacks until one side is wiped out
        System.out.println("\n--- Battle Begins! ---");
        Random random = new Random(42); // fixed seed for reproducibility
        int round = 1;

        while(blueArmy.wardOff(0) && redArmy.wardOff(0)) {
            System.out.println("\n====== Round " + round + " ======");

            if(random.nextInt(2) == 0) {
                // Blue attacks Red
                int damage = blueArmy.hit();
                System.out.println("Blue Army attacks Red Army with " + damage + " total damage");
                boolean redAlive = redArmy.wardOff(damage);
                if(!redAlive) {
                    System.out.println(">>> Red Army has been destroyed!");
                    break;
                }
            } else {
                // Red attacks Blue
                int damage = redArmy.hit();
                System.out.println("Red Army attacks Blue Army with " + damage + " total damage");
                boolean blueAlive = blueArmy.wardOff(damage);
                if(!blueAlive) {
                    System.out.println(">>> Blue Army has been destroyed!");
                    break;
                }
            }
            round++;
        }

// Final death count
        System.out.println("\n--- Battle Summary ---");
        System.out.println("Total soldiers fallen: " + DeathCountObserver.getInstance().getDeathCount());

// ============================================
// Section 3.3: Abstract Factory Demo
// ============================================

        System.out.println("\n\n========== SECTION 3.3: ABSTRACT FACTORY ==========\n");

// --- Medieval Army ---
        System.out.println("--- Creating Medieval Army ---");
        ArmyFactory medievalFactory = new MedievalFactory();

        GeneralProxySoldier knight = (GeneralProxySoldier) medievalFactory.createHorseMan("Sir Lancelot");
        knight.addEquipment(medievalFactory.createWeapon1());  // Sword
        knight.addEquipment(medievalFactory.createWeapon2());  // Spear
        knight.addEquipment(medievalFactory.createArmor());    // Armor

        GeneralProxySoldier medievalFootman = (GeneralProxySoldier) medievalFactory.createInfantryMan("Footman Arthur");
        medievalFootman.addEquipment(medievalFactory.createWeapon1());  // Sword
        medievalFootman.addEquipment(medievalFactory.createArmor());    // Armor

        SoldierGroup medievalArmy = new SoldierGroup("Medieval Army");
        medievalArmy.add(knight);
        medievalArmy.add(medievalFootman);

        System.out.println("Medieval Army hit power: " + medievalArmy.hit());

// --- WorldWar Army ---
        System.out.println("\n--- Creating WorldWar Army ---");
        ArmyFactory worldWarFactory = new WorldWarFactory();

        GeneralProxySoldier wwSoldier1 = (GeneralProxySoldier) worldWarFactory.createInfantryMan("Private Ryan");
        wwSoldier1.addEquipment(worldWarFactory.createWeapon1());  // Rifle
        wwSoldier1.addEquipment(worldWarFactory.createWeapon2());  // Grenade
        wwSoldier1.addEquipment(worldWarFactory.createArmor());    // Steel Helmet

        GeneralProxySoldier wwSoldier2 = (GeneralProxySoldier) worldWarFactory.createInfantryMan("Sergeant Miller");
        wwSoldier2.addEquipment(worldWarFactory.createWeapon1());  // Rifle
        wwSoldier2.addEquipment(worldWarFactory.createArmor());    // Steel Helmet

        SoldierGroup worldWarArmy = new SoldierGroup("WorldWar Army");
        worldWarArmy.add(wwSoldier1);
        worldWarArmy.add(wwSoldier2);

        System.out.println("WorldWar Army hit power: " + worldWarArmy.hit());

// --- SciFi Army ---
        System.out.println("\n--- Creating SciFi Army ---");
        ArmyFactory sciFiFactory = new ScienceFictionFactory();

        GeneralProxySoldier cyborg1 = (GeneralProxySoldier) sciFiFactory.createHorseMan("Commander Nova");
        cyborg1.addEquipment(sciFiFactory.createWeapon1());  // Laser Sword
        cyborg1.addEquipment(sciFiFactory.createWeapon2());  // Bio Weapon
        cyborg1.addEquipment(sciFiFactory.createArmor());    // Nano Armor

        GeneralProxySoldier cyborg2 = (GeneralProxySoldier) sciFiFactory.createInfantryMan("Trooper Zephyr");
        cyborg2.addEquipment(sciFiFactory.createWeapon1());  // Laser Sword
        cyborg2.addEquipment(sciFiFactory.createArmor());    // Nano Armor

        SoldierGroup sciFiArmy = new SoldierGroup("SciFi Army");
        sciFiArmy.add(cyborg1);
        sciFiArmy.add(cyborg2);

        System.out.println("SciFi Army hit power: " + sciFiArmy.hit());

// --- Cross-era compatibility demonstration ---
        System.out.println("\n--- Abstract Factory Compatibility Guarantee ---");
        System.out.println("Medieval factory only produces Medieval equipment (Sword, Spear, Armor)");
        System.out.println("WorldWar factory only produces WorldWar equipment (Rifle, Grenade, SteelHelmet)");
        System.out.println("SciFi factory only produces SciFi equipment (LaserSword, BioWeapon, NanoArmor)");
        System.out.println("A Medieval soldier CANNOT accidentally receive SciFi equipment");
        System.out.println("because the factory interface enforces era-compatible product families.");

// --- Display all armies ---
        System.out.println("\n--- All Factory Armies ---");
        DisplayVisitor factoryDisplay = new DisplayVisitor();

        System.out.println("Medieval Army:");
        medievalArmy.accept(factoryDisplay);

        System.out.println("\nWorldWar Army:");
        DisplayVisitor wwDisplay = new DisplayVisitor();
        worldWarArmy.accept(wwDisplay);

        System.out.println("\nSciFi Army:");
        DisplayVisitor sciFiDisplay = new DisplayVisitor();
        sciFiArmy.accept(sciFiDisplay);

// --- Cross-era runtime enforcement demo ---
        System.out.println("\n--- Cross-Era Runtime Enforcement Demo ---");

        // Same era — should work fine
        GeneralProxySoldier testSoldier = (GeneralProxySoldier) worldWarFactory.createInfantryMan("Test-WW-Soldier");
        testSoldier.addEquipment(worldWarFactory.createWeapon1());  // Rifle on WW soldier — OK
        System.out.println("WorldWar soldier equipped with WorldWar Rifle — OK");

        try {
            testSoldier.addEquipment(medievalFactory.createWeapon1());  // Sword (MEDIEVAL) on WW soldier
            System.out.println("ERROR: Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            System.out.println("CAUGHT: " + e.getMessage());
        }

        try {
            GeneralProxySoldier medievalSoldier = (GeneralProxySoldier) medievalFactory.createInfantryMan("Test-Medieval");
            medievalSoldier.addEquipment(sciFiFactory.createWeapon1());  // LaserSword (SCIFI) on Medieval soldier
            System.out.println("ERROR: Should have thrown exception!");
        } catch (IllegalArgumentException e) {
            System.out.println("CAUGHT: " + e.getMessage());
        }

        System.out.println("\nEra runtime enforcement is working correctly!");
    }
}