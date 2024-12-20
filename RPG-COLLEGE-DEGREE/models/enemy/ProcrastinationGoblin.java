package models.enemy;

import util.Colors;
import util.Util;

public class ProcrastinationGoblin extends Minions {
    
    public ProcrastinationGoblin(int enemyHealth, int enemyDamage, String enemyName) {
        super(enemyHealth, enemyDamage, enemyName);
    }

    @Override
    public void initialDescription(String playerCourse){

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Oh, hello there, " + playerCourse + " student. Are you sure you want to study right now?");
        System.out.println("Why not check your social media for just a minute? No need to rush\"" );
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.sc.nextLine();
        
        // PRINT PLAYER HEADER
        Util.printHeaderPlayer();


        System.out.println("\n\"I need to focus! I won\'t let you get in the way!\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println("\n\"Hah! Focus? You can't escape me. I'll make sure that every time you try to work,");
        System.out.println("you'll feel the pull of distractions\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();;
    }

    @Override
    public void description(){

        Util.printHeaderLineNarrator();
        System.out.print("\nYou encounter a: PROCRASTINATION GOBLIN\n");

        System.out.println("\nDescription:");
        System.out.println("The Procrastination Goblin is a sneaky creature that thrives on distractions. It");
        System.out.println("appears during tough tasks, tempting players with, \"just one more episode.\" It\'s");
        System.out.println("colorful skin symbolizes the distractions, challenging players to stay focused.\n");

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
            case 0: System.out.println(getEnemyName() + " uses " + Colors.PURPLE + "[Distraction Dance !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as you can\'t \n" +
                    "resist the urge to scroll through memes!"); break;
            case 1: System.out.println(getEnemyName() + " throws " + Colors.PURPLE + "[Netflix Nudge !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as it convinces \n" +
                    "you to binge-watch another episode! "); break;
        }
        Util.sc.nextLine();

        System.out.println(Colors.CYAN + "[ Enemy Phrase ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println("\"You can finish that later... after this cat video\"\n"); break;
            case 1: System.out.println("\"Why not check your notifications real quick?\"\n"); break;
        }

        // SHOW ENEMY HEALTH
        Util.showEnemyHealth();

        System.out.println("\n");
        Util.printLine();

        Util.sc.nextLine();
        return baseDamage;
    }


}