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


public class BSCRIM extends Player {

    private SpecialSkill skill;
    public static final int MAX_HEALTH = 130;
    public static final int MAX_MANA = 100;

    public static final int SKILL_2_MANA_COST = 60;
    public static final int SKILL_3_MANA_COST = 65;
    public static final int SKILL_5_MANA_COST = 70;
    public static final int SKILL_6_MANA_COST = 75;

    public BSCRIM(int playerHealth, int playerXP, int playerMana, int playerMoney, int playerLvl, String playerName, String playerCourse){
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
        System.out.println("\t1.) Administer a Lie Detector Test\t\t\t\t( " + Colors.RED + " 20 - 25 DMG  " + Colors.RESET + "| " + Colors.BLUE + "MANA GAIN: 20 " + Colors.RESET +") ");
        System.out.println("\t2.) Conduct a Criminal Profiling Analysis\t\t\t( " + Colors.RED + " 35 - 40 DMG  " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: 60 " + Colors.RESET +") ");
        System.out.println("\t3.) PEW PEW PEW American Style!\t\t\t\t\t( " + Colors.RED + " 48 - 50 DMG  " + Colors.RESET + "| " + Colors.GREEN + "-10 HP " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: 65 " + Colors.RESET +") ");
        System.out.println("\t4.) Negotiate for a chance at victory ~ Roll the dice of fate\t( " + Colors.RED + "INSTANT DEATH " + Colors.RESET + "| " +Colors.BRIGHT_CYAN + "1 / 5 chances " + Colors.RESET + ") ");
        System.out.println("\t----------------------------------------------------------------------------------");

        if(Util.ITEM_1_UNLOCKED)
            System.out.println("\t5.) Interrogation Intimidation\t\t\t\t\t( " + Colors.RED + "    80 DMG  " + Colors.RESET + "  | " + Colors.BRIGHT_PURPLE + "MANA COST: 70 " + Colors.RESET +") ");
        else
            System.out.println("\t5.) LOCKED");
        if(Util.ITEM_2_UNLOCKED)
            System.out.println("\t6.) KABOM KABOM KABOM\t\t\t\t\t\t( " + Colors.RED + "   200 DMG  " + Colors.RESET + "  | " + Colors.BRIGHT_PURPLE + "MANA COST: 75 " + Colors.RESET +") ");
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
                    case 1: gainMana(20, MAX_HEALTH); break;
                    case 2: if(getPlayerMana() >= SKILL_2_MANA_COST){
                        useMana(SKILL_2_MANA_COST); break;
                    }else{
                        System.out.print(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                    }
                    case 3: if(getPlayerMana() >= SKILL_3_MANA_COST){
                        useMana(SKILL_3_MANA_COST); takeDamage(10); break;
                    }else{
                        System.out.print(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                    }
                    case 5: if(getPlayerMana() >= SKILL_5_MANA_COST && Util.ITEM_1_UNLOCKED){
                        useMana(SKILL_5_MANA_COST); break;
                    }else{
                        System.out.print(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
                    }
                    case 6: if(getPlayerMana() >= SKILL_6_MANA_COST && Util.ITEM_2_UNLOCKED){
                        useMana(SKILL_6_MANA_COST); break;
                    }else{
                        System.out.print(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); continue;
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
    public String playerAttackName() {
        return switch (OPTION) {
            case 1 -> "A LIE DETECTOR TEST";
            case 2 -> "CRIMINAL PROFILING ANALYSIS";
            case 3 -> "PEW PEW PEW";
            case 4 -> "NEGOTIATION TACTIC";
            case 5 -> "INTERROGATION INTIMIDATION";
            case 6 -> "KABOM KABOM KABOM";
            default -> "NOTHING. LITERALLY NOTHING";
        };
    }


    @Override
    public int damageLevel(){
        int damage = 0;
        switch(OPTION){
            case 1: damage = Util.generateDamage(20, 25); break;    // skill 1
            case 2: damage = Util.generateDamage(35, 40); break;    // skill 2
            case 3: damage = Util.generateDamage(48, 50); break;    // skill 3
            case 4: damage = Util.handleOptionFour(); break;        // option 4
            case 5: damage = 80; break;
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
