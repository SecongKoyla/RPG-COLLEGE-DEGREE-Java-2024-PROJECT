package util;

import models.Player;
import scenes.Scenes;
import models.enemy.*;
import static scenes.BackgroundStory.firstBattleDoneMonologue;


public class World {
    
    private static int DAMAGE;
    private static int PLAYER_DAMAGE_TAKEN;
    
    // WORLD ONE - LIBRARY
    public static void worldOne(Player player) {


        switch(Util.generateDamage(0,1)){
            case 0:
                Util.minion = new ProcrastinationGoblin(60,Util.minionDamage(),"Procrastination Goblin"); break;
            case 1:
                Util.minion = new PeerPressureWitch(60,Util.minionDamage(),"Peer Pressure Witch"); break;
        }

        Util.clearScreen();
        Util.minion.initialDescription(player.getPlayerCourse());
        Util.clearScreen();
        Util.minion.description();
        Util.clearScreen();

        int round = 1;
        while(Util.minion.getEnemyHealth() > 0){

            Util.printLine();
            System.out.println(Colors.YELLOW + "\n\t\t\t **    R O U N D  -  "  + round++ + "    **" + Colors.RESET);

            player.showOption();                                                                       // PLAYER WILL CHOOSE OPTION
            DAMAGE = player.damageLevel();                                                             // TAKE THE OPTION NUMBER AND IT CORRESPOND TO THAT DAMAGE
            PLAYER_DAMAGE_TAKEN = Util.minion.enemyDamagedPhrase(DAMAGE, player.playerAttackName());   // MINION WIL TAKE DAMAGE ~ WITH ATTACK PHRASE
            player.takeDamage(PLAYER_DAMAGE_TAKEN);                                                    // PLAYER WILL TAKE DAMAGE FROM MINION

            Util.handlePlayerDefeat(player);                                                           // HANDLE PLAYER DEFEAT
            Util.clearScreen();
        }

        if(Util.minion.getEnemyHealth() <= 0){
            int xp = Util.minion.xpGive(25);
            player.gainExpAndLvlUp(xp);
            player.gainMoney(20);
        }

        Util.FIRST_BATTLE_DONE = true;
        if(Util.firstTutorialGoblinDone == 1){
            firstBattleDoneMonologue();
            System.out.print(Colors.BOLD + Colors.PURPLE + "\n\nPress enter to continue..." + Colors.RESET);
            Util.sc.nextLine();
            Util.clearScreen();

            Scenes.fourthScene();
            Util.firstTutorialGoblinDone++;
        }else{
            // CALL END OPTION ------------------------------------------------------------------------------------------
            Util.actionSelection(player);
        }
    }

    // WORLD TWO - GLE
    public static void worldTwo(Player player) {

            switch(Util.generateDamage(0,1)){
                case 0:
                    Util.minion = new DeadlineThing(80, Util.minionDamage(),"Deadline Thing"); break;
                case 1:
                    Util.minion = new SleeplessBanshee(80, Util.minionDamage(), "Sleepless Banshee"); break;
            }

            Util.clearScreen();
            Util.minion.initialDescription(player.getPlayerCourse());
            Util.clearScreen();
            Util.minion.description();
            Util.clearScreen();

            int round = 1;
            while(Util.minion.getEnemyHealth() > 0){

                Util.printLine();
                System.out.println(Colors.YELLOW + "\n** Round " + round++ + " **" + Colors.RESET);

                player.showOption();                                                                       // PLAYER WILL CHOOSE OPTION
                DAMAGE = player.damageLevel();                                                             // TAKE THE OPTION NUMBER AND IT CORRESPOND TO THAT DAMAGE
                PLAYER_DAMAGE_TAKEN = Util.minion.enemyDamagedPhrase(DAMAGE, player.playerAttackName());   // MINION WIL TAKE DAMAGE ~ WITH ATTACK PHRASE
                player.takeDamage(PLAYER_DAMAGE_TAKEN);                                                    // PLAYER WILL TAKE DAMAGE FROM MINION

                Util.handlePlayerDefeat(player);                                                           // HANDLE PLAYER DEFEAT
                Util.clearScreen();
            }

            if(Util.minion.getEnemyHealth() <= 0){
                int xp = Util.minion.xpGive(50);
                player.gainExpAndLvlUp(xp);
                player.gainMoney(25);
            }
            // CALL END OPTION ------------------------------------------------------------------------------------------
            Util.actionSelection(player);

    }


    // WORLD TWO - GLE
    public static void worldThree(Player player) {


            switch(Util.generateDamage(0,1)){
                case 0:
                    Util.minion = new QuizSpectre(100, Util.minionDamage(), "Quiz Spectre"); break;
                case 1:
                    Util.minion = new BurnoutCerberus(100, Util.minionDamage(), "Burnout Cerberus"); break;
            }

            Util.clearScreen();
            Util.minion.initialDescription(player.getPlayerCourse());
            Util.clearScreen();
            Util.minion.description();
            Util.clearScreen();

            int round = 1;
            while(Util.minion.getEnemyHealth() > 0){

                Util.printLine();
                System.out.println(Colors.YELLOW + "\n** Round " + round++ + " **" + Colors.RESET);

                player.showOption();                                                                       // PLAYER WILL CHOOSE OPTION
                DAMAGE = player.damageLevel();                                                             // TAKE THE OPTION NUMBER AND IT CORRESPOND TO THAT DAMAGE
                PLAYER_DAMAGE_TAKEN = Util.minion.enemyDamagedPhrase(DAMAGE, player.playerAttackName());   // MINION WIL TAKE DAMAGE ~ WITH ATTACK PHRASE
                player.takeDamage(PLAYER_DAMAGE_TAKEN);                                                    // PLAYER WILL TAKE DAMAGE FROM MINION

                Util.handlePlayerDefeat(player);                                                           // HANDLE PLAYER DEFEAT
                Util.clearScreen();
            }

            if(Util.minion.getEnemyHealth() <= 0){
                int xp = Util.minion.xpGive(75);
                player.gainExpAndLvlUp(xp);
                player.gainMoney(30);
            }
            // CALL END OPTION ------------------------------------------------------------------------------------------
            Util.actionSelection(player);

    }
}
