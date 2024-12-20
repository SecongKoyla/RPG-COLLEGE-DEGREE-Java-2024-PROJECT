package models.enemy;

import util.Colors;
import util.Util;


public class SleeplessBanshee extends Minions {

    public SleeplessBanshee(int enemyHealth, int enemyDamage, String enemyName) {
        super(enemyHealth, enemyDamage, enemyName);
    }

    @Override
    public void initialDescription(String playerCourse){

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"You think you can stay awake forever? My whispers will keep you tossing and turning,\nyour mind racing with thoughts.\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.sc.nextLine();

        // PRINT PLAYER HEADER
        Util.printHeaderPlayer();

        System.out.println("\n\"I need rest to stay sharp. I won\'t let exhaustion defeat me!\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Hah! Rest? You\'ll be mine soon, eyes heavy, mind clouded. Soon you\'ll collapse\nunder the weight of sleepless nights.\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public void description(){

        Util.printHeaderLineNarrator();
        System.out.print("\nYou encounter a: SLEEPLESS BANSHEE\n");

        System.out.println("\nDescription:");
        System.out.println("The Sleepless Banshee haunts late-night hours, whispering anxieties that keep students");
        System.out.println("awake. With hollow eyes and a draining presence, her wails echo worries of unfinished");
        System.out.println("assignments and looming exams, making rest feel impossible.\n");

        Util.printHeaderLineNarrator();

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public int enemyDamagedPhrase(int damage, String attackName){

        takeDamage(damage);
        if(getEnemyHealth() <= 0){
            System.out.println(Colors.GREEN + "\nA critical hit!" + Colors.RESET +" You strike the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ]" + Colors.RESET + ", and it begins to fade, unable to keep up with your focused effort.");
            System.out.println(Colors.BRIGHT_CYAN + "\n" +
                    "░█  ░█ ▀█▀ ░█▀▀█ ▀▀█▀▀ ░█▀▀▀█ ░█▀▀█ ░█  ░█ █ \n" +
                    " ░█░█  ░█  ░█     ░█   ░█  ░█ ░█▄▄▀ ░█▄▄▄█ ▀ \n" +
                    "  ▀▄▀  ▄█▄ ░█▄▄█  ░█   ░█▄▄▄█ ░█ ░█   ░█   ▄" + Colors.RESET);

            System.out.println(Colors.YELLOW + "\nYou\'ve defeated the " + getEnemyName() + "!\n\n" + Colors.RESET);

            Util.printLine();
            Util.sc.nextLine();
            Util.clearScreen();

            return 0;

        }else{
            System.out.println(Colors.GREEN + "\n[ You use " + attackName + " attack! ]" + Colors.RESET);

            if(damage == 0){
                System.out.println("A glancing blow! You hit the " + getEnemyName() + ", but it dodges. " + Colors.RED + "NO DAMAGE DEALT!" + Colors.RESET);
            }else{
                switch(Util.generateDamage(0, 5)){
                    case 0: System.out.println("You hit the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "It sighs, but lazily stays put!"); break;
                    case 1: System.out.println("You struck the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "It grumbles, but refuses to move!"); break;
                    case 2: System.out.println("You strike hard, dealing " + Colors.RED + "[ " + damage + " DMG! ]" + Colors.RESET + " to the " + getEnemyName() + ". Its body trembles,\nbut it refuses to give up!"); break;
                    case 3: System.out.println("You hit the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "The creature stumbles, bloodied\nand battered, but it clings to the fight. "); break;
                    case 4: System.out.println("The " + getEnemyName() + " suffers " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + "It looks exhausted, but its willpower\nkeeps it standing."); break;
                    case 5: System.out.println("You land a solid hit on the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + " It reels from the\nattack, but its fury grows even stronger.");
                }
            }
            Util.sc.nextLine();
        }
        return enemyAttack(damage);
    }

    @Override
    public int enemyAttack(int damage){

        int baseDamage = 0;
        if(damage == 0)
            baseDamage += Util.DEFAULT_DMG;
        else
            baseDamage = Util.minionDamage();

        System.out.println(Colors.RED + "[ Enemy Attack ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println(getEnemyName() + " shrieks " + Colors.PURPLE + "[Restless Night !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as your body\nrefuses to rest, leaving you groggy and unfocused!"); break;
            case 1: System.out.println(getEnemyName() + " uses " + Colors.PURPLE + "[Drowsy Hex !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as waves of exhaustion\nslow your thoughts and reactions!"); break;
        }
        Util.sc.nextLine();

        System.out.println(Colors.CYAN + "[ Enemy Phrase ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println("\"Sleep is for the weak!\"\n"); break;
            case 1: System.out.println("\"Why rest when you can stay up all night thinking?\"\n"); break;
        }

        // SHOW ENEMY HEALTH
        Util.showEnemyHealth();

        System.out.println("\n");
        Util.printLine();

        Util.sc.nextLine();
        return baseDamage;
    }


}