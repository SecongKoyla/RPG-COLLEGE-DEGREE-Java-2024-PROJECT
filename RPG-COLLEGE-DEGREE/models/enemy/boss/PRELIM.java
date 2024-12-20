package models.enemy.boss;

import models.Player;
import models.enemy.Minions;
import models.enemy.SpecialSkill;
import scenes.Scenes;
import util.Colors;
import util.Util;

import java.util.InputMismatchException;

import static models.course.BSIT.*;

import static util.Util.minion;

public class PRELIM extends Minions implements SpecialSkill {

    public PRELIM(int enemyHealth, int enemyDamage, String enemyName) {
        super(enemyHealth, enemyDamage, enemyName);
    }

    @Override
    public void initialDescription(String playerCourse) {

        Util.WORLD_UNLOCKED = 1;

        System.out.println(Colors.BRIGHT_RED + "\n\n" +
                "░█▀▀█ ░█▀▀█ ░█▀▀▀ ░█    ▀█▀ ░█▀▄▀█   █ \n" +
                "░█▄▄█ ░█▄▄▀ ░█▀▀▀ ░█    ░█  ░█░█░█   ▀ \n" +
                "░█    ░█ ░█ ░█▄▄▄ ░█▄▄█ ▄█▄ ░█  ░█   ▄" + Colors.RESET);

        System.out.println(Colors.RED + "\n\"If you really want this, remember: I am PRELIM ~ GateKeeper of Uncertainty, \nand I will test your resolve like never before.\"" + Colors.RESET);

        Util.sc.nextLine();
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.clearScreen();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println(Colors.BRIGHT_RED + "\n\"Welcome to the unknown, " + Scenes.PLAYER_NAME + ". Your future hangs in the balance,\nand only I can reveal what lies ahead. Will you crumble under the pressure?\"" + Colors.RESET);
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT PLAYER HEADER
        Util.printHeaderPlayer();

        System.out.println("\n\"I won\'t let fear of the unknown stop me! I\'ll push through, no matter what...\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println(Colors.BRIGHT_RED + "\n\"Brave words, but you can\'t see the challenges that await. Doubt will consume\nyou soon enough.\"" + Colors.RESET);
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public void description() {

        Util.printHeaderLineNarrator();
        System.out.print("\nYou encounter a: PRELIM - GATEKEEPER OF UNCERTAINTY \n");

        System.out.println("\nDescription:");
        System.out.println("This entity guards the gateway to your future. The Gatekeeper of Uncertainty ");
        System.out.println("thrives on doubt, casting a shadow of unpredictability. Shrouded in mystery,");
        System.out.println("it makes students question their choices.\n");

        Util.printHeaderLineNarrator();

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public int enemyDamagedPhrase(int damage, String attackName) {

        takeDamage(damage);
        if (getEnemyHealth() <= 0) {
            System.out.println(Colors.GREEN + "\nA critical hit!" + Colors.RESET + " You strike the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ]" + Colors.RESET + ", and it begins to fade, unable to keep up with your focused effort.");
            System.out.println(Colors.BRIGHT_CYAN + "\n" +
                    "░█  ░█ ▀█▀ ░█▀▀█ ▀▀█▀▀ ░█▀▀▀█ ░█▀▀█ ░█  ░█ █ \n" +
                    " ░█░█  ░█  ░█     ░█   ░█  ░█ ░█▄▄▀ ░█▄▄▄█ ▀ \n" +
                    "  ▀▄▀  ▄█▄ ░█▄▄█  ░█   ░█▄▄▄█ ░█ ░█   ░█   ▄" + Colors.RESET);

            System.out.println(Colors.YELLOW + "\nYou've defeated the " + getEnemyName() + "!\n\n" + Colors.RESET);

            Util.printLine();
            Util.sc.nextLine();
            Util.clearScreen();

            return 0;

        } else {
            System.out.println(Colors.GREEN + "\n[ You use " + attackName + " attack! ]" + Colors.RESET);

            if (damage == 0) {
                System.out.println("A glancing blow! You hit the " + getEnemyName() + ", but it dodges. " + Colors.RED + "NO DAMAGE DEALT!" + Colors.RESET);
            } else {
                switch (Util.generateDamage(0, 5)) {
                    case 0: System.out.println("You hit the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "It sighs, but lazily stays put!\n"); break;
                    case 1: System.out.println("You struck the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "It grumbles, but refuses to move!\n"); break;
                    case 2: System.out.println("You strike hard, dealing " + Colors.RED + "[ " + damage + " DMG! ]" + Colors.RESET + " to the " + getEnemyName() + ". Its body trembles,\nbut it refuses to give up!\n"); break;
                    case 3: System.out.println("You hit the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "The creature stumbles, bloodied\nand battered, but it clings to the fight.\n");break;
                    case 4: System.out.println("The " + getEnemyName() + " suffers " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "It looks exhausted, but its willpower\nkeeps it standing.\n"); break;
                    case 5: System.out.println("You land a solid hit on the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + " It reels from the\nattack, but its fury grows even stronger.\n"); break;
                }
            }
            Util.sc.nextLine();
        }
        return enemyAttack(damage);
    }

    @Override
    public int enemyAttack(int damage) {

        int baseDamage = 0;
        if (damage == 0)
            baseDamage += Util.DEFAULT_DMG;
        else
            baseDamage = Util.bossDamage();

        System.out.println(Colors.RED + "[ Enemy Attack ]" + Colors.RESET);
        switch (Util.generateDamage(0, 1)) {
            case 0:
                System.out.println(getEnemyName() + " wields " + Colors.PURPLE + "[Confusion Blast !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as unexpected\nquestions leave you bewildered!");
                break;
            case 1:
                System.out.println(getEnemyName() + " uses " + Colors.PURPLE + "[Doubt Wave !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as uncertainty\nclouds your judgment, leading to poor decisions!");
                break;
        }
        Util.sc.nextLine();

        System.out.println(Colors.CYAN + "[ Enemy Phrase ]" + Colors.RESET);
        switch (Util.generateDamage(0, 1)) {
            case 0:
                System.out.println("\"Do you really know the answer, or are you just guessing?\"\n");
                break;
            case 1:
                System.out.println("\"Doubt yourself! You’re not ready for this!\"\n");
                break;
        }

        // SHOW ENEMY HEALTH
        Util.showEnemyHealth();

        System.out.println("\n");
        Util.printLine();

        // USE SPECIAL SKILL
        generateOutcome(2);

        Util.sc.nextLine();
        return baseDamage;
    }

    @Override
    public boolean generateOutcome(int max) {
        System.out.println("USING SPECIAL SKILL");
        int unlucky = Util.random.nextInt(max);
        System.out.println("UNLUCKY NUMBER: " + unlucky);

        if (unlucky == 1)
            return Util.UNLUCKY = true;
        else
            return Util.UNLUCKY = false;
    }

    @Override
    public void useSpecialSkill() {

        System.out.println(minion.getEnemyName() + " \nUSES HIS SPECIAL SKILL: SKILL DISABLED!");

        System.out.println(Colors.BRIGHT_CYAN + "\n" +
                "▒█▀▀▀█ ▒█░▄▀ ▀█▀ ▒█░   ▒█░     ▒█▀▀▄ ▀█▀ ▒█▀▀▀█ ░█▀▀█ ▒█▀▀█ ▒█░   ▒█▀▀▀ ▒█▀▀▄ \n" +
                " ▀▀▀▄▄ ▒█▀▄  ▒█░ ▒█░   ▒█░     ▒█ ▒█ ▒█░  ▀▀▀▄▄ ▒█▄▄█ ▒█▀▀▄ ▒█░   ▒█▀▀▀ ▒█ ▒█ \n" +
                "▒█▄▄▄█ ▒█ ▒█ ▄█▄ ▒█▄▄█ ▒█▄▄█   ▒█▄▄▀ ▄█▄ ▒█▄▄▄█ ▒█ ▒█ ▒█▄▄█ ▒█▄▄█ ▒█▄▄▄ ▒█▄▄▀" + Colors.RESET);

        System.out.println("\nWhat will you do?\n");
        switch (Scenes.PLAYER_COURSE) {
            case 1:
                System.out.println("\t1.) Code a distraction blocker\t\t\t\t\t( " + Colors.RED + " 10 - 20 DMG  " + Colors.RESET + "| " + Colors.BLUE + "MANA GAIN: 25"  + Colors.RESET + " ) ");
                System.out.println("\t2.) Deploy a firewall to protect your focus\t\t\t( " + Colors.RED + " 21 - 30 DMG  " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: 40"  + Colors.RESET + " ) ");
                System.out.println("\t3.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t4.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t----------------------------------------------------------------------------------");
                System.out.println("\t5.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t6.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                break;
            case 2:
                System.out.println("\t1.) Administer a Healing Bandage with Damage\t\t\t( " + Colors.RED + "  5 - 15 DMG " + Colors.RESET + " | " + Colors.GREEN + "+15 HP " + Colors.RESET + "| " + Colors.BLUE + "MANA GAIN: 15 " + Colors.RESET + ") ");
                System.out.println("\t2.) Deploy a Sterile Field for Focus\t\t\t\t( " + Colors.RED + " 15 - 25 DMG " + Colors.RESET + " | " + Colors.BRIGHT_PURPLE + "MANA COST: 30 " + Colors.RESET + ") ");
                System.out.println("\t3.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t4.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t----------------------------------------------------------------------------------");
                System.out.println("\t5.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t6.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                break;
            case 3:
                System.out.println("\t1.) Administer a Lie Detector Test\t\t\t\t( " + Colors.RED + " 20 - 25 DMG  " + Colors.RESET + "| " + Colors.BLUE + "MANA GAIN: 20 " + Colors.RESET + ") ");
                System.out.println("\t2.) Conduct a Criminal Profiling Analysis\t\t\t( " + Colors.RED + " 35 - 40 DMG  " + Colors.RESET + "| " + Colors.BRIGHT_PURPLE + "MANA COST: 60 " + Colors.RESET + ") ");
                System.out.println("\t3.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t4.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t----------------------------------------------------------------------------------");
                System.out.println("\t5.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                System.out.println("\t6.) " + Colors.BRIGHT_CYAN + Colors.BOLD + "DISABLED" + Colors.RESET);
                break;
        }

//============================================================================
        while (true) {
            System.out.print("\n> ");
            try {
                Player.OPTION = Util.sc.nextInt();
                Util.sc.nextLine();

                if (Player.OPTION == 3 || Player.OPTION == 4) {
                    System.out.print(Colors.BRIGHT_CYAN + "OPTION " + Player.OPTION + " IS DISABLED" + Colors.RESET);
                    continue;
                }

                if ((Player.OPTION == 5 ) || (Player.OPTION == 6 )) {
                    System.out.print(Colors.BRIGHT_CYAN + "OPTION " + Player.OPTION + " IS DISABLED" + Colors.RESET);
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                System.out.print(Colors.CYAN + "That's not a valid integer. Please try again." + Colors.RESET);
                Util.sc.nextLine();
            }
        }

        switch (Scenes.PLAYER_COURSE) {

            case 1: // BSIT
                // USE OF ABILITIES
                switch (Player.OPTION) {
                    case 1:
                        gainMana(25, 100);
                        break;
                    case 2:
                        if (getPlayerMana() >= 40) {
                            useMana(40);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 3:
                        if (getPlayerMana() >= 50) {
                            useMana(50);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 5:
                        if (getPlayerMana() >= 60 && Util.ITEM_1_UNLOCKED) {
                            useMana(60);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 6:
                        if (getPlayerMana() >= 80 && Util.ITEM_2_UNLOCKED) {
                            useMana(80);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                }
                break;
            case 2: // BSN
                // USE OF ABILITIES
                switch (Player.OPTION) {
                    case 1:
                        gainHP(15, 200);
                        gainMana(15, 75);
                        break;
                    case 2:
                        if (getPlayerMana() >= 30) {
                            useMana(30);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 3:
                        if (getPlayerMana() >= 45) {
                            useMana(45);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 5:
                        if (getPlayerMana() >= 50 && Util.ITEM_1_UNLOCKED) {
                            useMana(50);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 6:
                        if (getPlayerMana() >= 65 && Util.ITEM_2_UNLOCKED) {
                            useMana(65);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                }
                break;
            case 3: // BSCRIM
                // USE OF ABILITIES
                switch (Player.OPTION) {
                    case 1:
                        gainMana(20, 120);
                        break;
                    case 2:
                        if (getPlayerMana() >= 60) {
                            useMana(600);
                            break;
                        } else {
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                        }
                    case 3:
                        if (getPlayerMana() >= 65) {
                            useMana(65);
                            takeDamage(10);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 5:
                        if (getPlayerMana() >= 70 && Util.ITEM_1_UNLOCKED) {
                            useMana(70);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                    case 6:
                        if (getPlayerMana() >= 75 && Util.ITEM_2_UNLOCKED) {
                            useMana(75);
                            break;
                        } else
                            System.out.println(Colors.BRIGHT_BLUE + "NOT ENOUGH MANA FOR THIS ACTION!" + Colors.RESET); break;
                }
                break;
        }


    }


}


