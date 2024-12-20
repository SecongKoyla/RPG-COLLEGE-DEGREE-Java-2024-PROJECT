package models;

import util.Colors;
import util.Util;

import java.util.Scanner;

public abstract class Player {
    public static Scanner sc = new Scanner(System.in);
    private static int playerHealth;
    private int playerXP;
    private static int playerMana;
    private  int playerMoney;
    private int playerLvl;
    private final String playerName;
    private final String playerCourse;
    public static int OPTION;
    private int expTolvlup = 50;

    public Player(int playerHealth, int playerXP, int playerMana, int playerMoney, int playerLvl, String playerName, String playerCourse) {
        this.playerHealth = playerHealth;
        this.playerXP = playerXP;
        this.playerMana = playerMana;
        this.playerMoney = playerMoney;
        this.playerLvl = playerLvl;
        this.playerName = playerName;
        this.playerCourse = playerCourse;
    }

    public abstract void showOption();
    public abstract String playerAttackName();
    public abstract int damageLevel();
    public abstract int showChoices();


    public static int getPlayerHealth() {
        return playerHealth;
    }

    public int getPlayerXP() {
        return playerXP;
    }

    public static int getPlayerMana() {
        return playerMana;
    }

    public int getPlayerMoney() {
        return playerMoney;
    }

    public int getPlayerLvl() {
        return playerLvl;
    }

    public String getPlayerName() {
        return playerName;
    }

    public String getPlayerCourse() {
        return playerCourse;
    }

    public int getExpTolvlup() { return expTolvlup;}

    public void setPlayerHealth(int playerHealth) {
        this.playerHealth = playerHealth;
    }

    public void setPlayerXP(int playerXP) {
        this.playerXP = playerXP;
    }

    public void setPlayerMana(int playerMana) {
        this.playerMana = playerMana;
    }

    public void setPlayerLevel(int playerLvl) {
        this.playerLvl = playerLvl;
    }

    public void setPlayerMoney(int playerMoney) {
        this.playerMoney = playerMoney;
    }

    public int getMaxHealth() {
        return 0; // Change this value as needed
    }

    public int getMaxMana() {
        return 0;
    }

    public void setExpTolvlup(int expTolvlup) {
        this.expTolvlup = expTolvlup;
    }

    public void takeDamage(int damage){
        playerHealth -= damage;
        if(getPlayerHealth() <= 0){
            playerHealth = 0;
        }
    }

    public static void useMana(int manaCost) {
        playerMana -= manaCost;
        if (playerMana < 0) {
            playerMana = 0;
        }
    }

    public void gainMoney(int money) {
        playerMoney += money;
    }

    public static void gainMana(int manaGain, int maxMana) {
        playerMana += manaGain;
        if (playerMana >= maxMana) {
            playerMana = maxMana;
        }
    }

    public static void gainHP(int hpGain, int maxHP) {
        playerHealth += hpGain;
        if (playerHealth >= maxHP) {
            playerHealth = maxHP;
        }
    }


    public void gainExpAndLvlUp(int expGained){
        playerXP += expGained;
        if(playerXP > 300){
            playerXP = 300;
        }
        
        if(playerXP >= expTolvlup && playerLvl < 3){

            playerLvl++;

            System.out.println(Colors.BRIGHT_BLUE + "\n" +
                    "░█  ░█ ░█▀▀▀█ ░█ ░█    ░█ ░█ ░█▀▀█ ░█  ░█ ░█▀▀▀    ░█    ░█▀▀▀ ░█  ░█ ░█▀▀▀ ░█    ░█▀▀▄    ░█ ░█ ░█▀▀█ \n" +
                    "░█▄▄▄█ ░█  ░█ ░█ ░█    ░█▀▀█ ░█▄▄█  ░█░█  ░█▀▀▀    ░█    ░█▀▀▀  ░█░█  ░█▀▀▀ ░█    ░█ ░█    ░█ ░█ ░█▄▄█ \n" +
                    "  ░█   ░█▄▄▄█  ▀▄▄▀    ░█ ░█ ░█ ░█   ▀▄▀  ░█▄▄▄    ░█▄▄█ ░█▄▄▄   ▀▄▀  ░█▄▄▄ ░█▄▄█ ░█▄▄▀     ▀▄▄▀ ░█   " + Colors.RESET);


            System.out.println(Colors.BOLD + "\nLEVELED UP TO: " + Colors.BRIGHT_YELLOW + getPlayerLvl() + Colors.RESET);

            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
            Util.sc.nextLine();
            Util.clearScreen();

            if(playerLvl == 2){
                expTolvlup = 150;
            } else if (playerLvl == 3) {
                expTolvlup = 300;
            }


        }
    }

    public void resetPlayerStats(Player player) {
        player.setPlayerHealth(player.getMaxHealth());
        player.setPlayerXP(0);
        player.setPlayerMana(player.getMaxMana());
        player.setPlayerLevel(1);
        player.setPlayerMoney(0);
    }

}
