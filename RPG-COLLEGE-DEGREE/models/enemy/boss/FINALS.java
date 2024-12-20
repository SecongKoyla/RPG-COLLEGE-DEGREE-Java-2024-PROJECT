package models.enemy.boss;

import models.Player;
import models.enemy.Minions;
import models.enemy.SpecialSkill;
import util.Colors;
import util.Util;

import static util.Util.minion;

public class FINALS extends Minions implements SpecialSkill {

    public FINALS(int enemyHealth, int enemyDamage, String enemyName) {
        super(enemyHealth, enemyDamage, enemyName);
    }


    @Override
    public void initialDescription(String playerCourse){

        Util.WORLD_UNLOCKED = 3;

        System.out.println(Colors.BRIGHT_RED + "\n\n" +
                "▒█▀▀▀ ▀█▀ ▒█▄ ▒█ ░█▀▀█ ▒█░   ▒█▀▀▀█ \n" +
                "▒█▀▀▀ ▒█░ ▒█ █▒█ ▒█▄▄█ ▒█░    ▀▀▀▄▄ \n" +
                "▒█░   ▄█▄ ▒█  ▀█ ▒█ ▒█ ▒█▄▄█ ▒█▄▄▄█" + Colors.RESET);

        System.out.println(Colors.RED + "\n\"I am your ultimate challenge, I\'M SIR GWAPO KHAI! Prepare yourself, because I\'m\nabout to crush your BALLS! You\'ll have to prove, beyond a shadow of a doubt, that\nyou\'re truly worthy of this COLLEGE DEGREE. Show me what you\'re made of!\"\n" + Colors.RESET);

        Util.sc.nextLine();
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.clearScreen();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println(Colors.BRIGHT_RED + "\n\"So, you\'ve made it this far. But now the weight of every responsibility\nwill crush you. Finals are more than just exams; they are your ultimate test.\"" + Colors.RESET);
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT PLAYER HEADER
        Util.printHeaderPlayer();

        System.out.println("\n\"I\'ve faced all the challenges so far. I\'m ready for this final battle!\"");
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        // PRINT ENEMY HEADER
        Util.printHeaderEnemy();

        System.out.println(Colors.BRIGHT_RED + "\n\"Ready? You\'ve only just begun to feel the pressure. The real struggle is ahead,\nand I am far relentless than the others.\"" + Colors.RESET);
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
    }

    @Override
    public void description(){

        Util.printHeaderLineNarrator();
        System.out.print("\nYou encounter a: FINALS - THE MASTER OF PRESSURE \n");

        System.out.println("\nDescription:");
        System.out.println("The Overlord of Obligation embodies every responsibility a student has amassed,");
        System.out.println("with chains of deadlines binding it and eyes that spot every misstep. Towering");
        System.out.println("over you, it forces you to face all your academic duties at once your final test.\n");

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

            System.out.println(Colors.YELLOW + "\nYou've defeated the " + getEnemyName() + "!\n\n" + Colors.RESET);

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
                    case 3: System.out.println("You hit the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ] " + Colors.RESET + " The creature stumbles, bloodied\nand battered, but it clings to the fight. "); break;
                    case 4: System.out.println("The " + getEnemyName() + " suffers " + Colors.RED + "[ " + damage + " DMG! ]" + Colors.RESET + " It looks exhausted, but its willpower\nkeeps it standing."); break;
                    case 5: System.out.println("You land a solid hit on the " + getEnemyName() + " for " + Colors.RED + "[ " + damage + " DMG! ]" + Colors.RESET + " It reels from the\nattack, but its fury grows even stronger.");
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
            baseDamage = Util.bossDamage();

        System.out.println(Colors.RED + "[ Enemy Attack ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println(getEnemyName() + " wields " + Colors.PURPLE + "[Confusion Blast !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as unexpected\nquestions leave you bewildered!"); break;
            case 1: System.out.println(getEnemyName() + " uses " + Colors.PURPLE + "[Doubt Wave !] " + Colors.RESET + "You take " + Colors.RED + "[ " + baseDamage + " DMG! ] " + Colors.RESET + "as uncertainty\nclouds your judgment, leading to poor decisions!"); break;
        }
        Util.sc.nextLine();

        System.out.println(Colors.CYAN + "[ Enemy Phrase ]" + Colors.RESET);
        switch(Util.generateDamage(0, 1)){
            case 0: System.out.println("\"Do you really know the answer, or are you just guessing?\"\n"); break;
            case 1: System.out.println("\"Doubt yourself! You’re not ready for this!\"\n"); break;
        }

        // SHOW ENEMY HEALTH
        Util.showEnemyHealth();;

        System.out.println("\n");
        Util.printLine();

        // USE SPECIAL SKILL
        generateOutcome(5);

        Util.sc.nextLine();
        return baseDamage;
    }

    @Override
    public boolean generateOutcome(int max) {
        System.out.println("USING SPECIAL SKILL");
        int unlucky = Util.random.nextInt(max);
        System.out.println("UNLUCKY NUMBER: " + unlucky);

        if(unlucky == 1)
            return Util.UNLUCKY = true;
        else
            return Util.UNLUCKY = false;
    }

    @Override
    public void useSpecialSkill() {

        System.out.println(minion.getEnemyName() + " \nUSES HIS SPECIAL SKILL: OPTION BLOCKER!");

        System.out.println(Colors.BRIGHT_RED + "\n" +
                "▒█▀▀▀█ ▒█▀▀█ ▀▀█▀▀ ▀█▀ ▒█▀▀▀█ ▒█▄ ▒█   ▒█▀▀█ ▒█░   ▒█▀▀▀█ ▒█▀▀█ ▒█ ▄▀ ▒█▀▀▀ ▒█▀▀▄ \n" +
                "▒█  ▒█ ▒█▄▄█ ░▒█   ▒█░ ▒█  ▒█ ▒█▒█▒█   ▒█▀▀▄ ▒█░   ▒█  ▒█ ▒█  ░ ▒█▀▄  ▒█▀▀▀ ▒█ ▒█ \n" +
                "▒█▄▄▄█ ▒█░   ░▒█   ▄█▄ ▒█▄▄▄█ ▒█░ ▀█   ▒█▄▄█ ▒█▄▄█ ▒█▄▄▄█ ▒█▄▄█ ▒█ ▒█ ▒█▄▄▄ ▒█▄▄▀" + Colors.RESET);

        System.out.print("\n> ");
        Player.OPTION = 10;
        System.out.println("OPTION set to: " + Player.OPTION);
    }

}

