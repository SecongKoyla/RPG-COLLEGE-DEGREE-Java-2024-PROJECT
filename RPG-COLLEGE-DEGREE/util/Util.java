package util;

import models.course.BSCRIM;
import models.course.BSIT;
import models.course.BSN;
import models.Player;
import models.enemy.*;
import models.enemy.boss.FINALS;
import models.enemy.boss.PREFINALS;
import models.enemy.boss.PRELIM;
import scenes.Scenes;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

import static scenes.BackgroundStory.postShopTutorialMonologue;

public class Util {


    public static String USER_MOVE_INPUT;
    public static int PLAYER_X = 7;
    public static int PLAYER_Y = 1;
    public static boolean IS_MOVING = true;

    public static final Random random = new Random();
    public static final Scanner sc = new Scanner(System.in);
    private static final Util util = new Util();
    public static Minions minion = null;

    public static int WORLD_UNLOCKED = 1;
    public static int firstTutorialGoblinDone = 1;
    public static int LUCKY_NUMBER = 1;
    public static boolean UNLUCKY = false;

    //minion
    public static int MINION_DMG_WORLD_1_1 = 5;
    public static int MINION_DMG_WORLD_1_2 = 10;
    public static int MINION_DMG_WORLD_2_1 = 10;
    public static int MINION_DMG_WORLD_2_2 = 20;
    public static int MINION_DMG_WORLD_3_1 = 15;
    public static int MINION_DMG_WORLD_3_2 = 30;

    public static int DEFAULT_DMG = 13;

    public static int ENEMY_DMG_MIN;
    public static int ENEMY_DMG_MAX;

    // WORLD BOSS
    public static boolean WORLD_1_BOSS_DEFEAT = false;
    public static boolean WORLD_2_BOSS_DEFEAT = false;
    public static boolean WORLD_3_BOSS_DEFEAT = false;

    //BOSS
    public static int FIGHT_WORLD_BOSS = 1;


    public static int WORLD_1_XP_REQUIRED = 50;
    public static int WORLD_2_XP_REQUIRED = 150;
    public static int WORLD_3_XP_REQUIRED = 300;

    //shop
    public static boolean SHOP_TUTORIAL_DONE = false;
    public static boolean FIRST_BATTLE_DONE = false;
    public static boolean ITEM_1_UNLOCKED = false;
    public static boolean ITEM_2_UNLOCKED = false;



    // BOSS RANDOM DAMAGE
    public static int bossDamage(){

        //INCREASE DAMAGE ON BOSS DEPENDING ON THE WORLD
        switch (WORLD_UNLOCKED) {
            case 1:
                ENEMY_DMG_MIN = MINION_DMG_WORLD_1_1 + 5;
                ENEMY_DMG_MAX = MINION_DMG_WORLD_1_2 + 5;
                return generateDamage(ENEMY_DMG_MIN, ENEMY_DMG_MAX); // WORLD 1 BOSS DMG
            case 2:
                ENEMY_DMG_MIN = MINION_DMG_WORLD_2_1 + 5;
                ENEMY_DMG_MAX = MINION_DMG_WORLD_2_2 + 5;
                return generateDamage(ENEMY_DMG_MIN, ENEMY_DMG_MAX); // WORLD 2 BOSS DMG
            case 3:
                ENEMY_DMG_MIN = MINION_DMG_WORLD_3_1 + 5;
                ENEMY_DMG_MAX = MINION_DMG_WORLD_3_2 + 5;
                return generateDamage(ENEMY_DMG_MIN, ENEMY_DMG_MAX); // WORLD 3 BOSS DMG
        }

        return 0;
    }

    // MINION RANDOM DAMAGE
    public static int minionDamage(){

        //INCREASE DAMAGE ON MINION DEPENDING ON THE WORLD
        switch (WORLD_UNLOCKED) {
            case 1:
                ENEMY_DMG_MIN = MINION_DMG_WORLD_1_1;
                ENEMY_DMG_MAX = MINION_DMG_WORLD_1_2;
                return generateDamage(ENEMY_DMG_MIN, ENEMY_DMG_MAX); // WORLD 1 MINION DMG
            case 2:
                ENEMY_DMG_MIN = MINION_DMG_WORLD_2_1;
                ENEMY_DMG_MAX = MINION_DMG_WORLD_2_2;
                return generateDamage(ENEMY_DMG_MIN, ENEMY_DMG_MAX); // WORLD 2 MINION DMG
            case 3:
                ENEMY_DMG_MIN = MINION_DMG_WORLD_3_1;
                ENEMY_DMG_MAX = MINION_DMG_WORLD_3_2;
                return generateDamage(ENEMY_DMG_MIN, ENEMY_DMG_MAX); // WORLD 3 MINION DMG
        }

        return 0;
    }

    public static int generateDamage(int min, int max){
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }

    public static void showMap(Player player) {

        // SHOW THE MAP
        while (IS_MOVING) {

            clearScreen();
            System.out.println(Colors.BRIGHT_YELLOW + "\n" +
                    "\t    ▒█ ▄▀ ▀▀█▀▀ ▀█▀        ▒█ ▒█ ▒█▄░▒█ ▀█▀ ▒█ ░▒█ ▒█▀▀▀ ▒█▀▀█ ▒█▀▀▀█ ▀█▀ ▀▀█▀▀ ▒█ ░▒█ \n" +
                    "\t    ▒█▀▄   ▒█   ▒█    ▀▀   ▒█ ▒█ ▒█▒█▒█ ▒█░  ▒█▒█░ ▒█▀▀▀ ▒█▄▄▀  ▀▀▀▄▄ ▒█░  ▒█   ▒█▄▄▄█ \n" +
                    "\t    ▒█ ▒█  ▒█   ▄█▄         ▀▄▄▀ ▒█  ▀█ ▄█▄   ▀▄▀  ▒█▄▄▄ ▒█ ▒█ ▒█▄▄▄█ ▄█▄  ▒█    ░▒█░ " + Colors.RESET);

            showPlayerHealthMap(player);
            printMap();

            System.out.print("\n\nEnter your move (w/a/s/d): ");
            USER_MOVE_INPUT = sc.nextLine();

            switch (USER_MOVE_INPUT) {
                case "w": case "W": movePlayer(-1, 0); break;
                case "s": case "S": movePlayer(1, 0); break;
                case "a": case "A": movePlayer(0, -1); break;
                case "d": case "D": movePlayer(0, 1); break;
            }

            if (isOnInteractionTile(PLAYER_X, PLAYER_Y)) {
                handleInteraction(player);
            }

        }
    }

    public static void handleInteraction(Player player) {
        int tileNum = Character.getNumericValue(map[PLAYER_X][PLAYER_Y].charAt(1));

        switch (tileNum) {
            case 1: util.shop(tileNum, player); break;
            case 2:
                WORLD_UNLOCKED = 1;
                if(firstTutorialGoblinDone > 2)
                    Util.actionSelection(player);
                else
                    World.worldOne(player); break;
            case 3:
                WORLD_UNLOCKED = 2;
                if(firstTutorialGoblinDone > 2){

                    if(player.getPlayerLvl() < 2) {
                        System.out.println(Colors.BRIGHT_RED + "\n" +
                                "▀█▀ ▒█▄ ▒█ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀▀ ▒█▀▀▀ ▀█▀ ▒█▀▀█ ▀█▀ ▒█▀▀▀ ▒█▄ ▒█ ▀▀█▀▀  ▒█░   ▒█▀▀▀ ▒█░░▒█ ▒█▀▀▀ ▒█░   \n" +
                                "▒█░ ▒█▒█▒█  ▀▀▀▄▄ ▒█ ▒█ ▒█▀▀▀ ▒█▀▀▀ ▒█  ▒█    ▒█░ ▒█▀▀▀ ▒█▒█▒█ ░▒█░   ▒█░   ▒█▀▀▀ ░▒█▒█░ ▒█▀▀▀ ▒█░   \n" +
                                "▄█▄ ▒█░ ▀█ ▒█▄▄▄█  ▀▄▄▀ ▒█    ▒█    ▄█  ▒█▄▄█ ▄█▄ ▒█▄▄▄ ▒█░ ▀█ ░▒█░   ▒█▄▄█ ▒█▄▄▄  ░▀▄▀  ▒█▄▄▄ ▒█▄▄█" + Colors.RESET);
                        System.out.print(Colors.BOLD + Colors.ORANGE + "\nREQUIRED LEVEL: 2\n" + Colors.RESET);
                        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                        Util.sc.nextLine();

                    }else if(!WORLD_1_BOSS_DEFEAT) {
                        System.out.println(Colors.BRIGHT_CYAN + "\n" +
                                "▒█▀▀█ ░█▀▀█ ▒█▀▀▀█ ▒█▀▀▀█   ▒█▀▀█ ▒█▀▀█ ▒█▀▀▀ ▒█░░▒█ ▀█▀ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀▀█   ▒█▀▀▀ ▀▄ ▄▀ ░█▀▀█ ▒█▀▄▀█ \n" +
                                "▒█▄▄█ ▒█▄▄█  ▀▀▀▄▄  ▀▀▀▄▄   ▒█▄▄█ ▒█▄▄▀ ▒█▀▀▀ ░▒█▒█░ ▒█░ ▒█  ▒█ ▒█ ▒█  ▀▀▀▄▄   ▒█▀▀▀ ▒█░   ▒█▄▄█ ▒█▒█▒█ \n" +
                                "▒█░   ▒█ ▒█ ▒█▄▄▄█ ▒█▄▄▄█   ▒█    ▒█ ▒█ ▒█▄▄▄  ░▀▄▀  ▄█▄ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄▄█   ▒█▄▄▄ ▄▀ ▀▄ ▒█ ▒█ ▒█  ▒█" + Colors.RESET);
                        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                        sc.nextLine();
                        sc.nextLine();
                        clearScreen();
                        showMap(player);
                    }else{
                        Util.actionSelection(player);
                    }
                }
                else
                    World.worldTwo(player); break;
            case 4:
                WORLD_UNLOCKED = 3;
                if(firstTutorialGoblinDone > 2){

                    if(player.getPlayerLvl() < 3) {
                        System.out.println(Colors.BRIGHT_RED + "\n" +
                                "▀█▀ ▒█▄ ▒█ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀▀ ▒█▀▀▀ ▀█▀ ▒█▀▀█ ▀█▀ ▒█▀▀▀ ▒█▄ ▒█ ▀▀█▀▀  ▒█░   ▒█▀▀▀ ▒█░░▒█ ▒█▀▀▀ ▒█░   \n" +
                                "▒█░ ▒█▒█▒█  ▀▀▀▄▄ ▒█ ▒█ ▒█▀▀▀ ▒█▀▀▀ ▒█  ▒█    ▒█░ ▒█▀▀▀ ▒█▒█▒█ ░▒█░   ▒█░   ▒█▀▀▀ ░▒█▒█░ ▒█▀▀▀ ▒█░   \n" +
                                "▄█▄ ▒█░ ▀█ ▒█▄▄▄█  ▀▄▄▀ ▒█    ▒█    ▄█  ▒█▄▄█ ▄█▄ ▒█▄▄▄ ▒█░ ▀█ ░▒█░   ▒█▄▄█ ▒█▄▄▄  ░▀▄▀  ▒█▄▄▄ ▒█▄▄█" + Colors.RESET);
                        System.out.print(Colors.BOLD + Colors.ORANGE + "\nREQUIRED LEVEL: 3\n" + Colors.RESET);
                        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                        Util.sc.nextLine();

                    }else if(!WORLD_2_BOSS_DEFEAT) {
                        System.out.println(Colors.BRIGHT_CYAN + "\n" +
                                "▒█▀▀█ ░█▀▀█ ▒█▀▀▀█ ▒█▀▀▀█   ▒█▀▀█ ▒█▀▀█ ▒█▀▀▀ ▒█░░▒█ ▀█▀ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀▀█   ▒█▀▀▀ ▀▄ ▄▀ ░█▀▀█ ▒█▀▄▀█ \n" +
                                "▒█▄▄█ ▒█▄▄█  ▀▀▀▄▄  ▀▀▀▄▄   ▒█▄▄█ ▒█▄▄▀ ▒█▀▀▀ ░▒█▒█░ ▒█░ ▒█  ▒█ ▒█ ▒█  ▀▀▀▄▄   ▒█▀▀▀ ▒█░   ▒█▄▄█ ▒█▒█▒█ \n" +
                                "▒█░   ▒█ ▒█ ▒█▄▄▄█ ▒█▄▄▄█   ▒█    ▒█ ▒█ ▒█▄▄▄  ░▀▄▀  ▄█▄ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄▄█   ▒█▄▄▄ ▄▀ ▀▄ ▒█ ▒█ ▒█  ▒█" + Colors.RESET);
                        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                        sc.nextLine();
                        sc.nextLine();
                        clearScreen();
                        showMap(player);
                    }else{
                        Util.actionSelection(player);
                    }
                }
                else
                    World.worldThree(player); break;
        }
    }


    public static void gotoxy(int x, int y) {
        System.out.print("\033[" + y + ";" + x + "H");
    }


    public void shop(int playerTile, Player player) {
        int borderHeight = 20; // Initial height of the border
        int borderWidth = 86;

        if (FIRST_BATTLE_DONE && (firstTutorialGoblinDone == 2)) {
            clearScreen();
            firstTutorialGoblinDone++;

            System.out.println(Colors.BRIGHT_PURPLE + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
            System.out.printf(Colors.BRIGHT_PURPLE + "║" + Colors.RESET + "                                    SHOP KEEPER:                                    " + Colors.BRIGHT_PURPLE + "║" + Colors.RESET);
            System.out.println(Colors.BRIGHT_PURPLE + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);

            System.out.println("\n\"Ah, a " + player.getPlayerCourse() + " student who has survived their first battle! You must be");
            System.out.println("looking for something extra to help in your journey...");
            System.out.println("\n\n\"Perhaps a SPECIAL POWER, or a bit of REJUVENATION? They don\'t come cheap,\nbut they can turn the tide in your favor!\"\n\n");

            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
            Util.sc.nextLine();
            Util.clearScreen();

            postShopTutorialMonologue();
            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
            Util.sc.nextLine();
            Util.clearScreen();

            FIRST_BATTLE_DONE = false;
        }

        clearScreen();

        if (playerTile == 1) {
            boolean inShop = true;

            while (inShop) {
                drawBorder(borderWidth, borderHeight);

                gotoxy(2, 6);
                System.out.println("Welcome to the Shop!");
                gotoxy(2, 7);
                System.out.println("What would you like to do?");
                gotoxy(2, 8);
                System.out.println(Colors.BOLD + Colors.PURPLE + "1" + Colors.RESET + " - BUY");
                gotoxy(2, 9);
                System.out.println(Colors.BOLD + Colors.PURPLE + "2" + Colors.RESET + " - EXIT");
                gotoxy(2, 10);
                System.out.print("Input: ");
                int shopChoice;

                try {
                    shopChoice = sc.nextInt();
                } catch (InputMismatchException e) {
                    gotoxy(2, 19);
                    System.out.println("Sorry, its not among the options.                                                      ");
                    sc.next();
                    continue;
                }

                switch (shopChoice) {
                    case 1:
                        buySkill(player);
                        break;
                    case 2:
                        inShop = false;
                        break;
                    default:
                        gotoxy(2, 19);
                        System.out.println("Sorry, its not among the options.                                                      ");
                }
            }
        }
        SHOP_TUTORIAL_DONE = true;
        FIRST_BATTLE_DONE = false;
        sc.nextLine();

    }


    private void drawBorder(int borderWidth, int borderHeight) {
        gotoxy(0, 5);
        System.out.print(Colors.BRIGHT_BLUE + "╔" + "═".repeat(borderWidth - 2) + "╗" + Colors.RESET);

        // Draw the sides
        for (int i = 6; i < borderHeight + 6; i++) {
            gotoxy(0, i);
            System.out.print(Colors.BRIGHT_BLUE + "║" + Colors.RESET);
            gotoxy(borderWidth, i);
            System.out.print(Colors.BRIGHT_BLUE + "║" + Colors.RESET);
        }

        // Draw the bottom border
        gotoxy(0, borderHeight + 6);
        System.out.print(Colors.BRIGHT_BLUE + "╚" + "═".repeat(borderWidth - 2) + "╝" + Colors.RESET);
    }


    private void buySkill(Player player) {
        int borderHeight = 20; // InitialS height of the border
        int borderWidth = 86;

        drawBorder(borderWidth, borderHeight);
        // Determine the skills available based on player course
        String skill1 = "";
        String skill2 = "";
        int cost1 = 50;
        int cost2 = 50;
        int cost3 = 10;
        int cost4 = 25;

        if (player instanceof BSIT) {
            skill1 = Colors.BOLD +  "Healing Bandage with Damage";  // Replace with BSIT specific skill
            skill2 = Colors.BOLD +  "Sterile Field";  // Replace with BSIT specific skill
        } else if (player instanceof BSN) {
            skill1 = Colors.BOLD +  "Administer a Healing Bandage";  // BSN specific skill
            skill2 = Colors.BOLD +  "Deploy a Sterile Field";  // BSN specific skill
        } else if (player instanceof BSCRIM) {
            skill1 = Colors.BOLD +  "Lie Detector Test";  // BSCRIM specific skill
            skill2 = Colors.BOLD +  "Criminal Profiling Analysis";  // BSCRIM specific skill
        }

        gotoxy(2, 1);
        Util.showPlayerHealth(player);

        gotoxy(2, 12);
        System.out.println("Do you like something?");
        if (!Util.ITEM_1_UNLOCKED) {
            gotoxy(2, 13);
            System.out.println(Colors.BOLD + Colors.PURPLE + "1" + Colors.RESET + " - (" + skill1 + "), " + Colors.ORANGE +  "\tcost: " + Colors.BRIGHT_YELLOW + cost1 + Colors.RESET);
        } else {
            gotoxy(2, 13);
            System.out.println(Colors.BOLD + Colors.PURPLE + "1" + Colors.RESET + " - Item has been bought                              ");
        }
        if (!Util.ITEM_2_UNLOCKED) {
            gotoxy(2, 14);
            System.out.println(Colors.BOLD + Colors.PURPLE + "2" + Colors.RESET + " - (" + skill2 + "), " + Colors.ORANGE +  "\tcost: " + Colors.BRIGHT_YELLOW  + cost2 + Colors.RESET);
        } else {
            gotoxy(2, 14);
            System.out.println(Colors.BOLD + Colors.PURPLE + "2" + Colors.RESET + " - Item has been bought                              ");
        }
        gotoxy(2, 15);
        System.out.println(Colors.BOLD + Colors.PURPLE + "3" + Colors.BOLD + Colors.BRIGHT_GREEN + " - (Sudden Motivation), " + Colors.ORANGE +  "\tcost: " + Colors.BRIGHT_YELLOW  + cost3 + Colors.RESET);
        gotoxy(2, 16);
        System.out.println(Colors.BOLD + Colors.PURPLE + "4" + Colors.BOLD + Colors.BRIGHT_GREEN + " - (Rejuvenate), " + Colors.ORANGE +  "\t\tcost: " + Colors.BRIGHT_YELLOW  + cost4 + Colors.RESET);
        gotoxy(2, 17);
        System.out.println(Colors.BOLD + Colors.PURPLE + "5" + Colors.RESET + " - Back");
        gotoxy(2, 18);
        System.out.print("Input: ");

        int buyChoice = 0;

        try {
            buyChoice = sc.nextInt();
        } catch (InputMismatchException e) {
            gotoxy(2, 19);
            System.out.print("Sorry, its not among the options.                                                      ");
        }

        switch (buyChoice) {
            case 1:
                if (!Util.ITEM_1_UNLOCKED) {
                    if (player.getPlayerMoney() >= cost1) {
                        player.setPlayerMoney(player.getPlayerMoney() - cost1);  // Deduct cost
                        Util.ITEM_1_UNLOCKED = true;  // Unlock skill 1
                        gotoxy(2, 19);
                        System.out.println("You have unlocked " + skill1 + "!                                                      ");
                    } else {
                        gotoxy(2, 19);
                        System.out.println("Not enough money to buy " + skill1 + ".                                                      ");
                    }
                } else if (Util.ITEM_1_UNLOCKED) {
                    gotoxy(2, 19);
                    System.out.println("Item have already been bought!                                                      ");
                }
                break;
            case 2:
                if (!Util.ITEM_2_UNLOCKED) {
                    if (player.getPlayerMoney() >= cost2) {
                        player.setPlayerMoney(player.getPlayerMoney() - cost2);  // Deduct cost
                        Util.ITEM_2_UNLOCKED = true;                            // Unlock skill 2
                        gotoxy(2, 19);
                        System.out.println("You have unlocked " + skill2 + "!                                                      ");
                    } else {
                        gotoxy(2, 19);
                        System.out.println("Not enough money to buy " + skill2 + ".                                                      ");
                    }
                } else if (Util.ITEM_2_UNLOCKED) {
                    gotoxy(2, 19);
                    System.out.println("Item have already been bought!                                                      ");
                }
                break;
            case 3:
                int newHealth;
                if (player.getPlayerMoney() >= cost3) {
                    player.setPlayerMoney(player.getPlayerMoney() - cost3);  // Deduct cost
                    newHealth = (int) (player.getPlayerHealth() * 0.5);
                    player.gainHP(newHealth, player.getMaxHealth());

                    gotoxy(2, 19);
                    System.out.println("You have recovery 50% if your current health.                                                      ");
                } else {
                    gotoxy(2, 19);
                    System.out.println("Not enough money to buy Sudden Motivation.                                                       ");
                }
                break;
            case 4:
                if (player.getPlayerMoney() >= cost4) {
                    player.setPlayerMoney(player.getPlayerMoney() - cost4);  // Deduct cost
                    player.setPlayerHealth(player.getMaxHealth());
                    gotoxy(2, 19);
                    System.out.println("You have recovery 100% if your current health.                                                      ");
                } else {
                    gotoxy(2, 19);
                    System.out.println("Not enough money to buy Rejuvenate.                                                       ");
                }
                player.setPlayerHealth(player.getMaxHealth());
            case 5:
                return;
            default:
                gotoxy(2, 19);
                System.out.println("Sorry, its not among the options.                                                      ");
        }
    }


    // END ACTION SELECTION
    public static void actionSelection(Player player){

        clearScreen();
        showPlayerHealth(player);

        System.out.println("\n" +
                "█▀█ █▀█ ▀█▀ █ █▀█ █▄░█ █▀ ▀\n" +
                "█▄█ █▀▀ ░█░ █ █▄█ █░▀█ ▄█ ▄");

        System.out.println(Colors.HIGHLIGHT_GREEN + Colors.BOLD + "\n\t1. FACE CHALLENGES TO GET STRONGER");
        System.out.println(Colors.HIGHLIGHT_RED + Colors.BRIGHT_WHITE+ "\n\t2. FIGHT THE BOSS ON CURRENT LEVEL"  + Colors.RESET);
        System.out.println(Colors.BOLD  + Colors.HIGHLIGHT_PURPLE  + Colors.BRIGHT_BLUE + "\n\t3. LEAVE / GO TO MAP" + Colors.RESET);
        System.out.print("> ");
        int choice = 0;
        while(true){
            try{
                choice = sc.nextInt();
                if(choice < 1 || choice > 3){
                    System.out.println("\u001B[41m\u001B[30m Invalid choice. Please choose a course number between 1 and 3. :)\u001B[0m");
                    continue;
                }
                break;
            }catch(InputMismatchException e){
                System.out.println("\u001B[41m\u001B[30m That's not a valid integer. Please Try Again :)\u001B[0m");
                sc.nextLine();
            }
        }
        switch(choice){
            case 1:{
                switch (WORLD_UNLOCKED){
                    case 1: World.worldOne(player); sc.nextLine(); break;
                    case 2: World.worldTwo(player); sc.nextLine(); break;
                    case 3: World.worldThree(player); sc.nextLine(); break;
                }
            }
            case 2:{
                switch (WORLD_UNLOCKED){
                    case 1:
                        FIGHT_WORLD_BOSS = 1;
                        if(player.getPlayerXP() < WORLD_1_XP_REQUIRED){
                            System.out.println(Colors.BRIGHT_RED + "\n" +
                                    "▒█▄ ▒█ ▒█▀▀▀█ ▀▀█▀▀   ▒█▀▀▀ ▒█▄░▒█ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀█ ▒█ ▒█   ▀▄ ▄▀ ▒█▀▀█ \n" +
                                    "▒█▒█▒█ ▒█  ▒█  ▒█     ▒█▀▀▀ ▒█▒█▒█ ▒█  ▒█ ▒█ ▒█ ▒█ ▄▄ ▒█▀▀█    ▒█░  ▒█▄▄█ \n" +
                                    "▒█  ▀█ ▒█▄▄▄█  ▒█     ▒█▄▄▄ ▒█░ ▀█ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄█ ▒█ ▒█   ▄▀ ▀▄ ▒█   " + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.ORANGE + "\nREQUIRED XP: 50\n" + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                            sc.nextLine();
                            sc.nextLine();
                            clearScreen();
                            showMap(player);
                        }else{
                            if(!WORLD_1_BOSS_DEFEAT)
                                minion = new PRELIM(80, Util.bossDamage(), "PRELIM EXAM");
                            else{
                                System.out.println(Colors.BOLD + Colors.ORANGE + "\nALREADY PASSED THIS EXAM!" + Colors.RESET);
                                System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                                sc.nextLine();
                                sc.nextLine();
                                clearScreen();
                                actionSelection(player);
                            }
                        }break;

                    case 2:
                        FIGHT_WORLD_BOSS = 2;
                        if(player.getPlayerXP() < WORLD_2_XP_REQUIRED){
                            System.out.println(Colors.BRIGHT_RED + "\n" +
                                    "▒█▄ ▒█ ▒█▀▀▀█ ▀▀█▀▀   ▒█▀▀▀ ▒█▄░▒█ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀█ ▒█ ▒█   ▀▄ ▄▀ ▒█▀▀█ \n" +
                                    "▒█▒█▒█ ▒█  ▒█  ▒█     ▒█▀▀▀ ▒█▒█▒█ ▒█  ▒█ ▒█ ▒█ ▒█ ▄▄ ▒█▀▀█    ▒█░  ▒█▄▄█ \n" +
                                    "▒█  ▀█ ▒█▄▄▄█  ▒█     ▒█▄▄▄ ▒█░ ▀█ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄█ ▒█ ▒█   ▄▀ ▀▄ ▒█   " + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.ORANGE + "\nREQUIRED XP: 150\n" + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                            sc.nextLine();
                            sc.nextLine();
                            clearScreen();
                            showMap(player);
                        }else if(!WORLD_1_BOSS_DEFEAT){
                            System.out.println(Colors.BRIGHT_CYAN + "\n" +
                                    "▒█▀▀█ ░█▀▀█ ▒█▀▀▀█ ▒█▀▀▀█   ▒█▀▀█ ▒█▀▀█ ▒█▀▀▀ ▒█░░▒█ ▀█▀ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀▀█   ▒█▀▀▀ ▀▄ ▄▀ ░█▀▀█ ▒█▀▄▀█ \n" +
                                    "▒█▄▄█ ▒█▄▄█  ▀▀▀▄▄  ▀▀▀▄▄   ▒█▄▄█ ▒█▄▄▀ ▒█▀▀▀ ░▒█▒█░ ▒█░ ▒█  ▒█ ▒█ ▒█  ▀▀▀▄▄   ▒█▀▀▀ ▒█░   ▒█▄▄█ ▒█▒█▒█ \n" +
                                    "▒█░   ▒█ ▒█ ▒█▄▄▄█ ▒█▄▄▄█   ▒█    ▒█ ▒█ ▒█▄▄▄  ░▀▄▀  ▄█▄ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄▄█   ▒█▄▄▄ ▄▀ ▀▄ ▒█ ▒█ ▒█  ▒█" + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                            sc.nextLine();
                            sc.nextLine();
                            clearScreen();
                            showMap(player);
                        }else{
                            if(!WORLD_2_BOSS_DEFEAT)
                                minion = new PREFINALS(100, Util.bossDamage(), "PREFINALS EXAM");
                            else{
                                System.out.println(Colors.BOLD + Colors.ORANGE + "\nALREADY PASSED THIS EXAM!" + Colors.RESET);
                                System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                                sc.nextLine();
                                sc.nextLine();
                                clearScreen();
                                actionSelection(player);
                            }
                        }break;

                    case 3:
                        FIGHT_WORLD_BOSS = 3;
                        if(player.getPlayerXP() < WORLD_3_XP_REQUIRED){
                            System.out.println(Colors.BRIGHT_RED + "\n" +
                                    "▒█▄ ▒█ ▒█▀▀▀█ ▀▀█▀▀   ▒█▀▀▀ ▒█▄░▒█ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀█ ▒█ ▒█   ▀▄ ▄▀ ▒█▀▀█ \n" +
                                    "▒█▒█▒█ ▒█  ▒█  ▒█     ▒█▀▀▀ ▒█▒█▒█ ▒█  ▒█ ▒█ ▒█ ▒█ ▄▄ ▒█▀▀█    ▒█░  ▒█▄▄█ \n" +
                                    "▒█  ▀█ ▒█▄▄▄█  ▒█     ▒█▄▄▄ ▒█░ ▀█ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄█ ▒█ ▒█   ▄▀ ▀▄ ▒█   " + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.ORANGE + "\nREQUIRED XP: 300\n" + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                            sc.nextLine();
                            sc.nextLine();
                            clearScreen();
                            showMap(player);
                        }else if(!WORLD_2_BOSS_DEFEAT){
                            System.out.println(Colors.BRIGHT_CYAN + "\n" +
                                    "▒█▀▀█ ░█▀▀█ ▒█▀▀▀█ ▒█▀▀▀█   ▒█▀▀█ ▒█▀▀█ ▒█▀▀▀ ▒█░░▒█ ▀█▀ ▒█▀▀▀█ ▒█ ▒█ ▒█▀▀▀█   ▒█▀▀▀ ▀▄ ▄▀ ░█▀▀█ ▒█▀▄▀█ \n" +
                                    "▒█▄▄█ ▒█▄▄█  ▀▀▀▄▄  ▀▀▀▄▄   ▒█▄▄█ ▒█▄▄▀ ▒█▀▀▀ ░▒█▒█░ ▒█░ ▒█  ▒█ ▒█ ▒█  ▀▀▀▄▄   ▒█▀▀▀ ▒█░   ▒█▄▄█ ▒█▒█▒█ \n" +
                                    "▒█░   ▒█ ▒█ ▒█▄▄▄█ ▒█▄▄▄█   ▒█    ▒█ ▒█ ▒█▄▄▄  ░▀▄▀  ▄█▄ ▒█▄▄▄█  ▀▄▄▀ ▒█▄▄▄█   ▒█▄▄▄ ▄▀ ▀▄ ▒█ ▒█ ▒█  ▒█" + Colors.RESET);
                            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                            sc.nextLine();
                            sc.nextLine();
                            clearScreen();
                            showMap(player);
                        }else{
                            minion = new FINALS(120, Util.bossDamage(), "FINALS EXAM");
                        }
                }
                    int DAMAGE;
                    int PLAYER_DAMAGE_TAKEN;
                    Util.clearScreen();
                    Util.minion.initialDescription(player.getPlayerCourse());
                    Util.clearScreen();
                    Util.minion.description();
                    Util.clearScreen();

                    int round = 1;
                    while(Util.minion.getEnemyHealth() > 0){

                        Util.printLine();
                        System.out.println(Colors.YELLOW + "\n** Round " + round++ + " **" + Colors.RESET);

                        player.showOption();
                        DAMAGE = player.damageLevel();
                        PLAYER_DAMAGE_TAKEN = Util.minion.enemyDamagedPhrase(DAMAGE, player.playerAttackName());
                        player.takeDamage(PLAYER_DAMAGE_TAKEN);

                        Util.handlePlayerDefeat(player);
                        Util.clearScreen();
                    }

                    if(Util.minion.getEnemyHealth() <= 0){
                        int xp = Util.minion.xpGive(25);
                        player.gainExpAndLvlUp(xp);
                        player.gainMoney(20);
                        Util.UNLUCKY = false;
                    }

                    switch(WORLD_UNLOCKED){
                        case 1: WORLD_1_BOSS_DEFEAT = true; break;
                        case 2: WORLD_2_BOSS_DEFEAT = true; break;
                        case 3: WORLD_3_BOSS_DEFEAT = true;
                                clearScreen();
                                congratsPromt();
                                break;
                    }

                    if(WORLD_3_BOSS_DEFEAT){
                        congratsPromt();
                    }

                    Util.actionSelection(player); break;
            }
            case 3:{
                switch (WORLD_UNLOCKED){
                    case 1: Util.movePlayer(-1, 0); break;
                    case 2: Util.movePlayer(1, 0); break;
                    case 3: Util.movePlayer(-1, 0); break;
                }

                showMap(player);
            }
        }
    }


    public static void handlePlayerDefeat(Player player) {
        if (player.getPlayerHealth() <= 0) {
            System.out.println(Colors.BRIGHT_RED + "\n" +
                    "░█▀▀▄ ░█▀▀▀ ░█▀▀▀ ░█▀▀▀ ░█▀▀█ ▀▀█▀▀ █ \n" +
                    "░█ ░█ ░█▀▀▀ ░█▀▀▀ ░█▀▀▀ ░█▄▄█  ░█   ▀ \n" +
                    "░█▄▄▀ ░█▄▄▄ ░█    ░█▄▄▄ ░█ ░█  ░█   ▄" + Colors.RESET);
            sc.nextLine();
            clearScreen();
            printHeaderProf();

            System.out.println("\nAs the battle rages, your vision fades, and exhaustion hits hard. The weight of");
            System.out.println("lectures, assignments, and the pressure to succeed pulls you down. You collapse,");
            System.out.println("feeling the strain of your journey.");

            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
            Util.sc.nextLine();
            Util.clearScreen();

            Util.printHeaderLineNarrator();
            System.out.print("                                   What will you do?                                     " + Colors.RESET);
            Util.printHeaderLineNarrator();

            System.out.println("\n1. Give up and withdraw from the Knowledge Trials (Game Over)");
            System.out.println("2. Find your strength and return to the Course Selection Screen");

            int choice = -1;
            while (true) {
                System.out.print("\nChoose a NUMBER (1 or 2): ");
                try {
                    choice = Util.sc.nextInt();

                    if (choice == 1) {
                        printHeaderProf();

                        System.out.println("\n" + Colors.RED + "\tEverything goes dark as you accept defeat. " +
                                "\n\tSometimes, the path to a degree is just too tough."
                                + "\n\tGame Over. Take a break and come back stronger next time." + Colors.RESET);
                        Util.printHeaderLineNarrator();
                        System.exit(0);
                    } else if (choice == 2) {
                        printHeaderProf();

                        System.out.println("\n" + Colors.YELLOW + "You take a deep breath and shake off the fatigue. A voice echoes in your mind:"
                                + "\n\"This is just one challenge! You've got more ahead!\"" + Colors.RESET);
                        System.out.println("\n" + Colors.YELLOW + "With renewed determination, you stand up, ready to tackle"
                                + "\nyour academic journey once again." + Colors.RESET);

                        break;
                    } else {
                        System.out.println("\n" + Colors.RED + "Invalid choice. Please enter 1 or 2." + Colors.RESET);
                    }

                } catch (Exception e) {
                    System.out.println("\n" + Colors.RED + "That's not a valid integer. Please try again." + Colors.RESET);
                    Util.sc.nextLine();
                }
            }

            Util.clearScreen();
            player.resetPlayerStats(player);
            Scenes.secondScene();

            sc.nextLine();
            Scenes.thirdScene();

            Util.PLAYER_X = 7;
            Util.PLAYER_Y = 1;

            sc.nextLine();
            showMap(player);

        }
    }

    public static int handleOptionFour(){
        int n = Util.generateDamage(1,5);
        if(n == Util.LUCKY_NUMBER){
            System.out.println("\nYou got lucky!");
            return 500;
        }else{
            System.out.println("\nLUCKY NUMBER: 1");
            System.out.println("YOUR DICE IS... " + n);
            return 0;
        }
    }

    public static boolean isOnInteractionTile(int x, int y) {
        return map[x][y].matches("\\((\\d)\\)");
    }

    private static boolean isValidMove(int x, int y) {
        if (x < 0 || x >= map.length || y < 0 || y >= map[x].length) {
            return false;
        }
        return map[x][y].equals("[ ]") || map[x][y].matches("\\((\\d)\\)");
    }

    public static void movePlayer(int deltaX, int deltaY) {
        int newX = PLAYER_X + deltaX;
        int newY = PLAYER_Y + deltaY;

        if (isValidMove(newX, newY)) {
            PLAYER_X = newX;
            PLAYER_Y = newY;
        } else {
            System.out.println("Invalid move! Can't go there.");
        }
    }

    public static void printMap() {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (i == PLAYER_X && j == PLAYER_Y) {
                    System.out.print(Colors.GREEN + "(x) " + Colors.RESET);
                } else {
                    System.out.print(map[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    // CLEAR SCREEN
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                // Windows command to clear the screen
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void congratsPromt(){
        System.out.println(Colors.BRIGHT_BLUE + "\n" +
                "▒█▀▀█ ▒█▀▀▀█ ▒█▄ ▒█ ▒█▀▀█ ▒█▀▀█ ░█▀▀█ ▀▀█▀▀ ▒█ ▒█ ▒█░   ░█▀▀█ ▀▀█▀▀ ▀█▀ ▒█▀▀▀█ ▒█▄ ▒█ ▒█▀▀▀█ █ \n" +
                "▒█░   ▒█  ▒█ ▒█▒█▒█ ▒█ ▄▄ ▒█▄▄▀ ▒█▄▄█  ▒█░  ▒█ ▒█ ▒█░   ▒█▄▄█  ▒█░  ▒█░ ▒█  ▒█ ▒█▒█▒█  ▀▀▀▄▄ ▀ \n" +
                "▒█▄▄█ ▒█▄▄▄█ ▒█  ▀█ ▒█▄▄█ ▒█ ▒█ ▒█░▒█  ▒█░   ▀▄▄▀ ▒█▄▄█ ▒█ ▒█  ▒█░  ▄█▄ ▒█▄▄▄█ ▒█  ▀█ ▒█▄▄▄█ ▄" + Colors.RESET);

        printHeaderProf();
        System.out.println("After countless battles, sleepless nights, and trials that tested your soul, you have");
        System.out.println("conqured" + Colors.BOLD +" THE FINALS" + Colors.RESET + "the ultimate test of your perseverance, skill, and determination.");

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        System.out.println("\n\nThe once mighty guardian of academic doom lies defeated, and in your hands is the proof");
        System.out.println("of your triumph:" + Colors.BOLD + Colors.BRIGHT_YELLOW + " THE COLLEGE DEGREE" + Colors.RESET + ", a symbol of your hard-earned success.");

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();

        System.out.println(Colors.ITALIC_START + Colors.BOLD + "\n\n\"You have proven that no challenge is too great for those who persevere. This is");
        System.out.println("not the end of your journey, but the beginning of a future forged by your hard\nwork and resilience.\"");

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        clearScreen();

        System.out.println(Colors.BRIGHT_GREEN + "█▀█ █▀▀ █ █ █ ▄▀█ █▀█ █▀▄   █░█ █▄░█ █   █▀█ █▀▀ █▄▀ █▀▀ █▀▄ ▀   █▀▀ █▀█ █░  █░  █▀▀ █▀▀ █▀▀   █▀▄ █▀▀ █▀▀ █▀█ █▀▀ █▀▀\n" +
                                                 "█▀▄ ██▄ ▀▄▀▄▀ █▀█ █▀▄ █▄▀   █▄█ █░▀█ █▄▄ █▄█ █▄▄ █ █ ██▄ █▄▀ ▄   █▄▄ █▄█ █▄▄ █▄▄ ██▄ █▄█ ██▄   █▄▀ ██▄ █▄█ █▀▄ ██▄ ██▄" + Colors.RESET);

        System.out.println("                                                                                          \n" +
                "                                                                                  \n" +
                "                                                                                          \n" +
                "                                                                                          \n" +
                "                                                                                          \n" +
                "                                          ██████                                      \n" +
                "                                  ████████████████████                                    \n" +
                "                            ██████████████████████████████                                \n" +
                "                      ██████████▓▓██████████████▓▓██████████████                          \n" +
                "                    ████████████████████░░░░▒▒▒▒▓▓██████████████████                      \n" +
                "                      ██████████░░░░░░░░██████████████████████▓▓██████                    \n" +
                "                          ████░░████████████████████████████████████████                  \n" +
                "                            ░░  ██████████████████████████████████                        \n" +
                "                            ░░    ██████████████████████████                              \n" +
                "                            ░░░░  ▒▒▒▒██████▓▓████████▒▒▒▒                                \n" +
                "                            ░░░░▒▒▒▒▒▒▒▒▒▒██████▒▒▒▒▒▒▒▒▒▒▒▒                              \n" +
                "                          ░░░░▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒    ██                      \n" +
                "                          ░░░░░░▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒  ██░░██                    \n" +
                "                        ░░░░░░░░▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒██░░░░░░██                  \n" +
                "                      ░░░░░░░░▒▒████▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒▒░░██████░░██                \n" +
                "                        ░░░░  ██░░██░░░░░░░░░░░░░░▒▒████▒▒▒▒████░░░░░░░░██                \n" +
                "                            ██░░██░░██░░██████████▒▒▒▒░░░░░░░░░░░░░░░░██                  \n" +
                "                            ██░░██░░██░░██░░░░░░▒▒▒▒▒▒░░░░░░░░░░░░░░░░██                  \n" +
                "                              ▓▓░░░░██░░██████▒▒▒▒▒▒▒▒████████████████                    \n" +
                "                                ████▓▓██▓▓    ▒▒▒▒▒▒▒▒▒▒                                  \n" +
                "                                              ▒▒▒▒▒▒▒▒▒▒▒▒▒▒                              \n" +
                "                                            ▒▒▒▒▒▒  ▒▒▒▒▒▒                                \n" +
                "                                            ▒▒░░▒▒  ░░░░░░                                \n" +
                "                                            ░░  ░░                                        \n" +
                "                                                                                          \n" +
                "                                                                                       \n");

        System.exit(0);
    }

    public static void showPlayerHealth(Player player){
        System.out.println(Colors.BRIGHT_BLUE + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_BLUE + Colors.RESET + "        PLAYER HEALTH: " + Colors.GREEN + player.getPlayerHealth() + Colors.RESET + " | LEVEL " + Colors.GREEN + player.getPlayerLvl() + Colors.RESET + " | XP: " + Colors.GREEN + player.getPlayerXP() + Colors.RESET + "/" + Colors.GREEN + "%-3d"+ Colors.RESET + " | MANA: " + Colors.GREEN + player.getPlayerMana() + Colors.RESET + " | BALON: PHP " + Colors.BRIGHT_YELLOW + "%-9d" + Colors.BRIGHT_BLUE  + Colors.RESET, player.getExpTolvlup(), player.getPlayerMoney());
        System.out.println(Colors.BRIGHT_BLUE + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void showPlayerHealthMap(Player player){
        System.out.println(Colors.BRIGHT_BLUE + "\n\t  ╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_BLUE + "\t"+ Colors.RESET + "          PLAYER HEALTH: " + Colors.GREEN + player.getPlayerHealth() + Colors.RESET + " | LEVEL " + Colors.GREEN + player.getPlayerLvl() + Colors.RESET + " | XP: " + Colors.GREEN + player.getPlayerXP() + Colors.RESET + "/" + Colors.GREEN + "%-3d"+ Colors.RESET + " | MANA: " + Colors.GREEN + player.getPlayerMana() + Colors.RESET + " | BALON: PHP " + Colors.BRIGHT_YELLOW + "%-9d" + Colors.BRIGHT_BLUE  + Colors.RESET, player.getExpTolvlup(), player.getPlayerMoney());
        System.out.println(Colors.BRIGHT_BLUE + "\n\t  ╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void showEnemyHealth(){

        System.out.println(Colors.BRIGHT_RED + "╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_RED + " " + Colors.RESET + "            ENEMY HEALTH: " + Colors.GREEN + minion.getEnemyHealth() + Colors.RESET + " | DAMAGE:  " + Colors.GREEN + ENEMY_DMG_MIN + " - " + ENEMY_DMG_MAX + Colors.RESET + "  | " + "   %-25s "+ Colors.RED + "   " + Colors.RESET,  minion.getEnemyName());
        System.out.println(Colors.BRIGHT_RED + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void printHeaderLineNarrator(){
        System.out.printf(Colors.BLUE + "\n════════════════════════════════════════════════════════════════════════════════════\n" + Colors.RESET);
    }

    public static void printHeaderNarrator(){
        System.out.println(Colors.BRIGHT_BLUE + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_BLUE + "║" + Colors.RESET + "                                     Narrator:                                      " + Colors.BRIGHT_BLUE + "║" + Colors.RESET);
        System.out.println(Colors.BRIGHT_BLUE + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void printHeaderProf(){
        System.out.println(Colors.BRIGHT_CYAN + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_CYAN + "║" + Colors.RESET + "                                   Professor Abuloc:                                " + Colors.BRIGHT_CYAN + "║" + Colors.RESET);
        System.out.println(Colors.BRIGHT_CYAN + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void printHeaderEnemy(){
        System.out.println(Colors.BRIGHT_RED + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_RED + "║" + Colors.RESET + "                               %-22s                               " + Colors.BRIGHT_RED + "║" + Colors.RESET, minion.getEnemyName());
        System.out.println(Colors.BRIGHT_RED + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void printHeaderPlayer(){
        System.out.println(Colors.BRIGHT_YELLOW + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_YELLOW + "║" + Colors.RESET + "                               Player: %-14s                               " + Colors.BRIGHT_YELLOW + "║" + Colors.RESET, Scenes.PLAYER_NAME);
        System.out.println(Colors.BRIGHT_YELLOW + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);
    }

    public static void printLine(){
        System.out.println("----------------------------------------------------------------------------------");
    }

    public static String[][] map = {

            {Colors.BRIGHT_GREEN + "\n\n█▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀█" + Colors.RESET + Colors.BRIGHT_GREEN + "\n█                                                                                                         █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "  █", "           ", "█  ", "~~~~~~~~~~~~~~~", "   █", "                   ", "█  ", "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", " █", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "  █", " ", Colors.BOLD, "SHOP", Colors.RESET, "  ", "█ ", " ~~~~~~~~~~~~~~~", "   █", "   ", Colors.BOLD, "  GLE  ", "     ", Colors.RESET, "█  ", "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", " █", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "  █", "           ", "█  ", "~~~~~~~~~~~~~~~", "   █", "                   ", "█  ", "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~", " █", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "▄▄█", "   ", Colors.ORANGE+ Colors.BOLD + "[ ]" + Colors.RESET, " ", " ",  "█▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄█", Colors.RESET + "      ", Colors.ORANGE + Colors.BOLD + "[ ] " + Colors.RESET, "       ", "█▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄█", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "[ ]", "[ ]","(1)", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "(3)", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "[ ]", "[ ]", "[ ]", "[ ]", "(2)", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "(4)", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", "[ ]", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "▀▀█", "           ", Colors.ORANGE + Colors.BOLD + "[ ]" + Colors.RESET, "           ", "█▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀▀█", "               ", Colors.ORANGE + Colors.BOLD + "[ ]" + Colors.RESET, "               ", "█▀▀▀▀▀█", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "  █", "                           ", "█  ", "~~~~~~~~~~~~~~~", "  █", "                                   ", "█  ", "  █", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "  █", "        ",Colors.BOLD, "LIBRARY",Colors.RESET, "        ", "█  ", "~~~~~~~~~~~~~~~", "  █", "          " ,Colors.BOLD , "AUDITORIUM" ,Colors.RESET, "           ", "█  ", "  █", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█  " + Colors.RESET, "  █", "                           ", "█  ", "~~~~~~~~~~~~~~~", "  █", "                                   ", "█  ", "  █", Colors.BRIGHT_GREEN + "  █" + Colors.RESET},
            {Colors.BRIGHT_GREEN + "█                                                                                                         █\n" + Colors.RESET + Colors.BRIGHT_GREEN + "█▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄▄█" + Colors.RESET},




    };
}
