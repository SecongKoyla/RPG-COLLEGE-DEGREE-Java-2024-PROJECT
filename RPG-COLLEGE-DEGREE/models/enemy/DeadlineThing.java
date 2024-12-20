package models.enemy;

import util.Colors;
import util.Util;

public class DeadlineThing extends Minions {
    
    public DeadlineThing(int enemyHealth, int enemyDamage, String enemyName) {
        super(enemyHealth, enemyDamage, enemyName);
    }

    @Override
    public void initialDescription(String playerCourse){

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Tick-tock! Time\'s running out! You think you have enough time, but oh, how it slips\nthrough " +
                "your fingers.\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.sc.nextLine();

        // PRINT PLAYER HEADER
        Util.printHeaderPlayer();

        System.out.println("\n\"I still have time to finish if I focus now!\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Focus? Time won\'t wait for you. The more you scramble, the faster I close in.\nCan you feel it? " +
                "The pressure mounting?\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public void description(){

        Util.printHeaderLineNarrator();
        System.out.print("\nYou encounter a: DEADLINE THING\n");

        System.out.println("\nDescription:");
        System.out.println("The Deadline Thing is a shadowy creature filled with ticking clocks, embodying");
        System.out.println("the stress of looming deadlines. Constantly creeping closer, it pushes students");
        System.out.println("into frantic, last-minute decisions as time slips away.\"");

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
            case 0: System.out.println(getEnemyName() + " uses " + Colors.PURPLE + "[Time Crunch !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as you rush through your work with the clock\nticking down!"); break;
            case 1: System.out.println(getEnemyName() + " casts " + Colors.PURPLE + "[Panic Mode !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as your stress levels rise, causing mistakes\nin your final moments!"); break;
        }
        Util.sc.nextLine();

        System.out.println(Colors.CYAN + "[ Enemy Phrase ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println("\"Tick-tock, you\'re running out of time!\"\n"); break;
            case 1: System.out.println("\"The clock\' against you. Hurry up or fail!\"\n"); break;
        }

        // SHOW ENEMY HEALTH
        Util.showEnemyHealth();
        
        System.out.println("\n");
        Util.printLine();

        Util.sc.nextLine();
        return baseDamage;
    }


}