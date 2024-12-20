package models.enemy;

import util.Colors;
import util.Util;

public class PeerPressureWitch extends Minions {

    public PeerPressureWitch(int enemyHealth, int enemyDamage, String enemyName) {
        super(enemyHealth, enemyDamage, enemyName);
    }

    @Override
    public void initialDescription(String playerCourse){

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Come on, everyone's going out! Why sit here alone studying? You don't want to be\nthe only one left out, do you?\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.sc.nextLine();

        // PRINT PLAYER HEADER
        Util.printHeaderPlayer();
       
        System.out.println("\nI can't let others distract me from my goals. I need to stay on track!\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Stay on track? You're going to miss out on all the fun. Who needs grades when\nyou have friends?");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public void description(){

        Util.printHeaderLineNarrator();
        System.out.print("\nYou encounter a: PEER PRESSURE WITCH\n");

        System.out.println("\nDescription:");
        System.out.println("The Peer Pressure Witch is a cunning creature, adept at exploiting students' desire");
        System.out.println("to fit in. Cloaked in mist, she preys on your fear of missing out, tempting you away");
        System.out.println("from your studies with promises of fun and friendship, using her enchanting voice to");
        System.out.println("make you doubt your priorities.");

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
            case 0: System.out.println(getEnemyName() + " casts " + Colors.PURPLE + "[Group Assignment Guilt !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as you feel \n" +
                    "the need to work on a project you didn\'t even start! "); break;
            case 1: System.out.println(getEnemyName() + " uses " + Colors.PURPLE + "[FOMO Hex !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + " because everyone else is \n" +
                    "going out, and you're tempted to join! "); break;
        }
        Util.sc.nextLine();

        System.out.println(Colors.CYAN + "[ Enemy Phrase ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println("\"Everyone else is doing it. Why aren\'t you?\"\n"); break;
            case 1: System.out.println("\"Come on, just one night out won\'t hurt!\"\n"); break;
        }

        // SHOW ENEMY HEALTH
        Util.showEnemyHealth();

        System.out.println("\n");
        Util.printLine();

        Util.sc.nextLine();
        return baseDamage;
    }


}