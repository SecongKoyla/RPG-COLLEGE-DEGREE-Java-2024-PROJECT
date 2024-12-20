package models.course;

import models.Player;
import models.enemy.*;
import models.enemy.boss.FINALS;
import models.enemy.boss.PREFINALS;
import models.enemy.boss.PRELIM;
import util.Colors;
import util.Util;
import java.util.InputMismatchException;
import static scenes.Scenes.player;


public class BSN extends Player {

    SpecialSkill skill = null;
    public static final int MAX_HEALTH = 210;
    public static final int MAX_MANA = 95;


    private static final int SKILL_2_MANA_COST = 30;
    private static final int SKILL_3_MANA_COST = 45;
    private static final int SKILL_5_MANA_COST = 50;
    private static final int SKILL_6_MANA_COST = 65;

    public BSN(int playerHealth, int playerXP, int playerMana, int playerMoney, int playerLvl, String playerName, String playerCourse){
        super(playerHealth, playerXP, playerMana, playerMoney, playerLvl, playerName, playerCourse);
    }

    @Override
    public void showOption(){

        Util.showPlayerHealth(player);
        Util.showEnemyHealth();

        if(Util.UNLUCKY) {  // CODE WILL RUN IF FIGHTING THE BOSS

            switch (Util.FIGHT_WORLD_BOSS) {
                case 1: skill = new PRELIM(100, Util.bossDamage(), "PRELIM"); break;
                case 2: skill = new PREFINALS(120, Util.bossDamage(), "PRE-FINAL"); break;
                case 3: skill = new FINALS(150, Util.bossDamage(),"FINALS"); break;
            }
            skill.useSpecialSkill();
        }else{
            OPTION = showChoices(); // showing complete choices
        }
        sc.nextLine();


    }


    @Override
    public int showChoices(){

        System.out.println("\nWhat will you do?\n");
        System.out.println("\t1.) Administer a Healing Bandage with Damage\t\t\t( " + Colors.RED + "  5 - 15 DMG " + Colors.RESET + " | " + Colors.GREEN + "+15 HP " + Colors.RESET + "| " + Colors.BLUE + "MANA GAIN: 15 " + Colors.RESET +") ");
        System.out.println("\t2.) Deploy a Sterile Field for Focus\t\t\t\t( " + Colors.RED + " 15 - 25 DMG " + Colors.RESET + " | " + Colors.BRIGHT_PURPLE + "MANA COST: 30 " + Colors.RESET +") ");
        System.out.println("\t3.) Activate the IV Drip of Motivation\t\t\t\t( " + Colors.RED + " 30 - 49 DMG  " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: 45 " + Colors.RESET +") ");
        System.out.println("\t4.) Negotiate for a chance at victory ~ Roll the dice of fate\t( " + Colors.RED + "INSTANT DEATH " + Colors.RESET + "| " + Colors.BRIGHT_CYAN + "1 / 5 chances " + Colors.RESET + ") ");
        System.out.println("\t----------------------------------------------------------------------------------");

        if(Util.ITEM_1_UNLOCKED)
            System.out.println("\t5.) Call in the Nursing SWAT Team\t\t\t\t( " + Colors.RED + "    60 DMG  " + Colors.RESET + "  | " + Colors.BRIGHT_PURPLE + "MANA COST: 50 " + Colors.RESET +") ");
        else
            System.out.println("\t5.) LOCKED");
        if(Util.ITEM_2_UNLOCKED)
            System.out.println("\t6.) COVID-24 Injection\t\t\t\t\t\t( " + Colors.RED + "   200 DMG  " + Colors.RESET + "  | " + Colors.BRIGHT_PURPLE + "MANA COST: 65 " + Colors.RESET +") ");
        else
            System.out.println("\t6.) LOCKED");

        while(true){
            System.out.print("\n> ");
            try{
                OPTION =  sc.nextInt();

                if((OPTION == 5 && !Util.ITEM_1_UNLOCKED) || (OPTION == 6 && !Util.ITEM_2_UNLOCKED)){
                    System.out.print(Colors.RED + "OPTION " + OPTION + " IS LOCKED" + Colors.RESET); continue;
                }
                // USE OF ABILITIES
                switch(OPTION){
                    case 1: gainHP(15, MAX_HEALTH); gainMana(15, MAX_MANA); break;
                    case 2: if(getPlayerMana() >= SKILL_2_MANA_COST){
                                useMana(SKILL_2_MANA_COST); break;
                            }else{
                                System.out.println(Colors.BRIGHT_BLUE + "\nNOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                            }
                    case 3: if(getPlayerMana() >= SKILL_3_MANA_COST){
                                useMana(SKILL_3_MANA_COST); break;
                            }else{
                                System.out.println(Colors.BRIGHT_BLUE + "\nNOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                            }
                    case 5: if(getPlayerMana() >= SKILL_5_MANA_COST && Util.ITEM_1_UNLOCKED){
                                useMana(SKILL_5_MANA_COST); break;
                            }else{
                                System.out.println(Colors.BRIGHT_BLUE + "\nNOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                            }
                    case 6: if(getPlayerMana() >= SKILL_6_MANA_COST && Util.ITEM_2_UNLOCKED){
                                useMana(SKILL_6_MANA_COST); break;
                            }else{
                                System.out.println(Colors.BRIGHT_BLUE + "\nNOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                            }
                }break;

            }catch(InputMismatchException e){
                System.out.print(Colors.CYAN + "That's not a valid integer. Please try again." + Colors.RESET);
                sc.nextLine();
            }
        }
        return OPTION;
    }


    @Override
    public String playerAttackName(){
        return switch (OPTION) {
            case 1 -> "HEALING BANDAGE WITH DAMAGE";
            case 2 -> "STERILE FIELD";
            case 3 -> "IV DRIP OF MOTIVATION";
            case 4 -> "NEGOTIATION TACTIC";
            case 5 -> "NURSING SWAT TEAM";
            case 6 -> "COVID-24 INJECTION";
            default -> "NOTHING. LITERALLY NOTHING";
        };
    }


    @Override
    public int damageLevel(){
        int damage = 0;
        switch(OPTION){
            case 1: damage = Util.generateDamage(5, 15); break;     // skill 1
            case 2: damage = Util.generateDamage(15, 25); break;    // skill 2
            case 3: damage = Util.generateDamage(30, 49); break;    // skill 3
            case 4: damage = Util.handleOptionFour(); break;        // option 4
            case 5: damage = 60; break;
            case 6: damage = 200; break;
            case 7: damage = 9999; System.out.println("\nWOW YOU'RE AN INDIAN HACKER!\n\n"); break;
            default: System.out.println(Colors.RED + "\nINVALID CHOICE. ACTIONS HAVE CONSEQUENCES!" + Colors.RESET);
        }
        return damage;
    }


    @Override
    public int getMaxHealth() {
        return MAX_HEALTH;
    }

    @Override
    public int getMaxMana() {
        return MAX_MANA;
    }
}




