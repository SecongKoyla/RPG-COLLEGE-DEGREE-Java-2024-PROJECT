package scenes;

import models.course.BSCRIM;
import models.course.BSIT;
import models.course.BSN;
import models.Player;
import util.Colors;
import util.Util;
import util.World;

import java.util.InputMismatchException;



public class Scenes {


    public static String PLAYER_NAME = ""; // first scene
    public static int PLAYER_COURSE = 0; // second scene
    public static Player player = null;

    public static boolean tutorialActive = true;

    // FIRST SCENE
    public static void firstScene() {
        Util.printHeaderNarrator();

        System.out.println("\n\"Welcome to THE COLLEGE DEGREE, where only the bravest students can earn their");
        System.out.println("degree from the Knowledge Trials Institute. But beware! For this University is no ");
        System.out.println("ordinary place. It's filled with creatures that embody the very essence of academic\nstruggle.\n\n");

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.clearScreen();

        // PRINT PROF HEADER
        Util.printHeaderProf();

        System.out.println("\n\n\"Ah, a new student! Before we begin, tell me... What is your name?");

        // Ensure the user provides a valid name
        while (true) {
            System.out.print("\nENTER NAME: ");
            PLAYER_NAME = Util.sc.nextLine().trim();  // Get input and trim any leading/trailing spaces

            // If the input is empty after trimming, prompt the user again
            if (PLAYER_NAME.isEmpty()) {
                System.out.println(Colors.BOLD + Colors.ORANGE + "\nName cannot be empty. Please enter a valid name." + Colors.RESET);
            } else {
                break;  // Exit the loop if a valid name is entered
            }
        }

        // PRINT PROF HEADER
        Util.printHeaderProf();

        System.out.println("\n\"Very well, " + PLAYER_NAME + ". Welcome to the Knowledge Trials Institute. The battles ahead will");
        System.out.println("be fierce and the creatures you face will test both your mind and body.");
        System.out.println("ARE YOU READY TO EARN YOUR DEGREE?\"\n\n");

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.clearScreen();
    }


    // GETTING PLAYERS CHOSEN COURSE
    public static void secondScene(){

        System.out.println(Colors.BRIGHT_BLUE + "\n╔════════════════════════════════════════════════════════════════════════════════════╗" + Colors.RESET);
        System.out.printf(Colors.BRIGHT_BLUE + "║" + Colors.RESET + "                               Which student are you?                               " + Colors.BRIGHT_BLUE + "║" + Colors.RESET);
        System.out.println(Colors.BRIGHT_BLUE + "\n╚════════════════════════════════════════════════════════════════════════════════════╝" + Colors.RESET);

        System.out.println(Colors.YELLOW + "\n\n1. BS - Information Technology" + Colors.RESET);
        System.out.println("   -----------------------------\n");
        System.out.println(Colors.BOLD + "   Special Skill:" + Colors.PURPLE + "   Mana Boost" + Colors.RESET);
        System.out.println(Colors.GREEN + "   HP: " + Colors.RESET + "160");
        System.out.println(Colors.RED + "   DMG: " + Colors.RESET + "Medium");
        System.out.println();

        System.out.println(Colors.YELLOW + "2. BS - Nursing" + Colors.RESET);
        System.out.println("   -----------------------------\n");
        System.out.println(Colors.BOLD + "   Special Skill:" + Colors.RED + "   Healing Touch" + Colors.RESET);
        System.out.println(Colors.GREEN + "   HP: " + Colors.RESET + "210");
        System.out.println(Colors.RED + "   DMG: " + Colors.RESET + "Low");
        System.out.println();

        System.out.println(Colors.YELLOW + "3. BS - Criminology" + Colors.RESET);
        System.out.println("   -----------------------------\n");
        System.out.println(Colors.BOLD + "   Special Skill:" + Colors.BRIGHT_BLUE + "   High Damage" + Colors.RESET);
        System.out.println(Colors.GREEN + "   HP: " + Colors.RESET + "130");
        System.out.println(Colors.RED + "   DMG: " + Colors.RESET + "High");
        System.out.println();

        while(true){
            System.out.print("\nChoose a COURSE NUMBER (1-3): ");
            try{
                PLAYER_COURSE =  Util.sc.nextInt();
                if(PLAYER_COURSE < 1 || PLAYER_COURSE > 3){
                    System.out.println(Colors.RED + "\nInvalid choice. Please choose a course number between 1 and 3." + Colors.RESET);
                    continue;
                }
                break;
            }catch(InputMismatchException e){
                System.out.println(Colors.RED + "\nThat's not a valid integer. Please try again." + Colors.RESET);
                Util.sc.nextLine();
            }
        }
        Util.clearScreen();

    }

    // COURSE DESCRIPTION
    public static void thirdScene(){


        BackgroundStory.characterSelectionMonologue();

        System.out.print(Colors.BOLD + Colors.PURPLE + "\n\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.clearScreen();

        Util.printHeaderNarrator();

        switch(PLAYER_COURSE){
            case 1:
                System.out.println("\n\"You choose the IT course, where focus and logic will be your tools in overcoming");
                System.out.println("challenges...\""); break;
            case 2:
                System.out.println("\n\"You chose the Nursing course, where compassion and quick thinking will guide you");
                System.out.println("in saving lives...\""); break;
            case 3:
                System.out.println("\n\"You chose the Criminology course, where sharp instincts and investigative skills");
                System.out.println("will lead you to uncover the truth...\""); break;
        }
        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();


        System.out.println("\n\n\"You've chosen your path and entered the gates. Your " + Colors.UNDERLINE + Colors.BRIGHT_YELLOW +  "first destination" + Colors.RESET + " is the ");
        System.out.print(Colors.BOLD + Colors.RED + "LIBRARY DUNGEON." + Colors.RESET + " As you step inside, a dark atmosphere envelops you, filled\nwith ");
        System.out.println("shuffling papers and whispered secrets. Will you dare to explore?\"");

        System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
        Util.sc.nextLine();
        Util.clearScreen();

        //COURSE CHOOSING
        player = switch (PLAYER_COURSE) {
            case 1 -> new BSIT(160, 0, 120, 0, 1, PLAYER_NAME, "BS IT");
            case 2 -> new BSN(210, 0, 95, 0, 1, PLAYER_NAME, "BS Nursing");
            case 3 -> new BSCRIM(130, 0, 100, 0, 1, PLAYER_NAME, "BS Criminology");
            default -> null;
        };


    }

    // GO TO SHOP REQUIREMENT
    public static void fourthScene(){

        if(Util.FIRST_BATTLE_DONE){
            // PRINT PROF HEADER
            Util.printHeaderProf();
            System.out.println("\n\"Nice work, " + PLAYER_NAME + "! You\'ve tackled your first problem, just a taste of the college");
            System.out.println("challenges ahead. To navigate the hurdles of College....");
            System.out.println("\n\"You might need some extra help. Let\'s head to the shop and grab some supplies to\ntackle those pesky college problems!\"");
            System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
            Util.sc.nextLine();
            Util.clearScreen();

        }
    }



    // SHOW THE MAP
    public static void showMapTutorial(Player player, String playerName) {

        String input = "";
        while (tutorialActive) {

            Util.clearScreen();
            System.out.println(Colors.BRIGHT_YELLOW + "\n" +
                    "\t    ▒█ ▄▀ ▀▀█▀▀ ▀█▀        ▒█ ▒█ ▒█▄░▒█ ▀█▀ ▒█ ░▒█ ▒█▀▀▀ ▒█▀▀█ ▒█▀▀▀█ ▀█▀ ▀▀█▀▀ ▒█ ░▒█ \n" +
                    "\t    ▒█▀▄   ▒█   ▒█    ▀▀   ▒█ ▒█ ▒█▒█▒█ ▒█░  ▒█▒█░ ▒█▀▀▀ ▒█▄▄▀  ▀▀▀▄▄ ▒█░  ▒█   ▒█▄▄▄█ \n" +
                    "\t    ▒█ ▒█  ▒█   ▄█▄         ▀▄▄▀ ▒█  ▀█ ▄█▄   ▀▄▀  ▒█▄▄▄ ▒█ ▒█ ▒█▄▄▄█ ▄█▄  ▒█    ░▒█░ " + Colors.RESET);

            Util.printMap();

            if(Util.FIRST_BATTLE_DONE){
                System.out.println(Colors.CYAN + Colors.BOLD + "\nHEAD TOWARDS THE SHOP TO GET SOME SUPPLIES!" + Colors.RESET);
                System.out.print(Colors.BOLD + "\n\nEnter your move (w/a/s/d): " + Colors.RESET);
                input = Util.sc.nextLine();
            }

            if(!Util.FIRST_BATTLE_DONE){
                System.out.print(Colors.BOLD + "\n\nEnter your move (w/a/s/d): " + Colors.RESET);
                input = Util.sc.nextLine();
            }


            switch (input) {
                case "w": case "W": Util.movePlayer(-1, 0); break;
                case "a": case "A": Util.movePlayer(0, -1); break;
                case "s": case "S": Util.movePlayer(1, 0); break;
                case "d": case "D": Util.movePlayer(0, 1); break;
            }

            if (isOnInteractionTile(Util.PLAYER_X, Util.PLAYER_Y)) {
                handleInteraction(player, playerName);
            }


        }
    }

    public static boolean isOnInteractionTile(int x, int y) {
        return Util.map[x][y].matches("\\((\\d)\\)");
    }

    public static void handleInteraction(Player player, String playerName) {
        int titleNum = Character.getNumericValue(Util.map[Util.PLAYER_X][Util.PLAYER_Y].charAt(1));

        switch (titleNum) {
            case 1:
                if(Util.FIRST_BATTLE_DONE && !Util.SHOP_TUTORIAL_DONE){
                    Util utils = new Util();
                    utils.shop(titleNum, player);
                    tutorialActive = false;
                }else{
                    System.out.println(Colors.ORANGE + "\n" +
                            "▒█░   ▒█▀▀▀█ ▒█▀▀█ ▒█░▄▀ ▒█▀▀▀ ▒█▀▀▄ \n" +
                            "▒█░   ▒█  ▒█ ▒█    ▒█▀▄  ▒█▀▀▀ ▒█ ▒█ \n" +
                            "▒█▄▄█ ▒█▄▄▄█ ▒█▄▄█ ▒█ ▒█ ▒█▄▄▄ ▒█▄▄▀" + Colors.RESET);
                    System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                    Util.sc.nextLine();
                }break;

            case 2:
                if(!Util.FIRST_BATTLE_DONE && !Util.SHOP_TUTORIAL_DONE){
                    Util.sc.nextLine();
                    World.worldOne(player);
                }else{
                    System.out.println(Colors.ORANGE + "\n" +
                            "▒█░   ▒█▀▀▀█ ▒█▀▀█ ▒█░▄▀ ▒█▀▀▀ ▒█▀▀▄ \n" +
                            "▒█░   ▒█  ▒█ ▒█    ▒█▀▄  ▒█▀▀▀ ▒█ ▒█ \n" +
                            "▒█▄▄█ ▒█▄▄▄█ ▒█▄▄█ ▒█ ▒█ ▒█▄▄▄ ▒█▄▄▀" + Colors.RESET);
                    System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                    Util.sc.nextLine();

                }break;

            case 3, 4:
                System.out.println(Colors.ORANGE + "\n" +
                        "▒█░   ▒█▀▀▀█ ▒█▀▀█ ▒█░▄▀ ▒█▀▀▀ ▒█▀▀▄ \n" +
                        "▒█░   ▒█  ▒█ ▒█    ▒█▀▄  ▒█▀▀▀ ▒█ ▒█ \n" +
                        "▒█▄▄█ ▒█▄▄▄█ ▒█▄▄█ ▒█ ▒█ ▒█▄▄▄ ▒█▄▄▀" + Colors.RESET);
                System.out.print(Colors.BOLD + Colors.PURPLE + "\nPress enter to continue..." + Colors.RESET);
                Util.sc.nextLine();
        }
    }


}
