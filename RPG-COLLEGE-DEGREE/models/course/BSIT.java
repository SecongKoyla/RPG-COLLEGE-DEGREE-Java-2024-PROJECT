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


public class BSIT extends Player {

    SpecialSkill skill = null;
    private static final int MAX_HEALTH = 160;
    private static final int MAX_MANA = 120;

    private static final int SKILL_1_MANA_GAIN = 25;
    private static final int SKILL_2_MANA_COST = 40;
    private static final int SKILL_3_MANA_COST = 50;
    private static final int SKILL_5_MANA_COST = 60;
    private static final int SKILL_6_MANA_COST = 80;


    public BSIT(int playerHealth, int playerXP, int playerMana, int playerMoney, int playerLvl, String playerName, String playerCourse) {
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
            skill.useSpecialSkill(); //useOfAbilities();
        }else{
            OPTION = showChoices(); // showing complete choices
        }
        sc.nextLine();


    }


    @Override
    public int showChoices(){

        System.out.println("\nWhat will you do?\n");
        System.out.println("\t1.) Code a distraction blocker\t\t\t\t\t( " + Colors.RED + " 10 - 20 DMG  " + Colors.RESET + "| " + Colors.BLUE + "MANA GAIN: " + SKILL_1_MANA_GAIN +  Colors.RESET +" ) ");
        System.out.println("\t2.) Deploy a firewall to protect your focus\t\t\t( " + Colors.RED + " 21 - 30 DMG  " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: " + SKILL_2_MANA_COST + Colors.RESET + " ) ");
        System.out.println("\t3.) Launch a debug command to eliminate Distractions\t\t( " + Colors.RED + " 40 - 49 DMG  " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: " + SKILL_3_MANA_COST + Colors.RESET + " ) ");
        System.out.println("\t4.) Negotiate for a chance at victory ~ Roll the dice of fate\t( " + Colors.RED + "INSTANT DEATH " + Colors.RESET + "| " + Colors.BRIGHT_CYAN + "1 / 5 chances " + Colors.RESET + ") ");
        System.out.println("\t----------------------------------------------------------------------------------");

        if(Util.ITEM_1_UNLOCKED)
            System.out.println("\t5.) CODE RAGE! finally found the semicolon\t\t\t( " + Colors.RED + "    60 DMG  " + Colors.RESET + "  | " + Colors.BRIGHT_PURPLE + "MANA COST: " + SKILL_5_MANA_COST + Colors.RESET +" ) ");
        else
            System.out.println("\t5.) LOCKED");
        if(Util.ITEM_2_UNLOCKED)
            System.out.println("\t6.) MAGIC SOURCE! Stack Overflow Wisdom\t\t\t\t( " + Colors.RED + "   200 DMG  " + Colors.RESET + "  | " + Colors.BRIGHT_PURPLE + "MANA COST: " + SKILL_6_MANA_COST + Colors.RESET + " ) ");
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
                    case 1: gainMana(SKILL_1_MANA_GAIN, MAX_MANA); break;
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
            case 1 -> "DISTRACTION BLOCKER";
            case 2 -> "FIREWALL DEPLOYMENT";
            case 3 -> "DEBUG COMMAND";
            case 4 -> "NEGOTIATION TACTIC";
            case 5 -> "CODE RAGE";
            case 6 -> "MAGIC SOURCE";
            default -> "NOTHING. LITERALLY NOTHING";
        };
    }


    @Override
    public int damageLevel(){
        int damage = 0;
        switch(OPTION){
            case 1: damage = Util.generateDamage(10, 20); break;    // skill 1
            case 2: damage = Util.generateDamage(21, 30); break;    // skill 2
            case 3: damage = Util.generateDamage(40, 49); break;    // skill 3
            case 4: damage = Util.handleOptionFour(); break;        // option 4
            case 5: damage = 60; break;
            case 6: damage = 200; break;
            case 7: damage = 9999; System.out.println("\nWOW YOU'RE AN INDIAN HACKER!\n\n"); break;
            case 10: damage = 0; break;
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

