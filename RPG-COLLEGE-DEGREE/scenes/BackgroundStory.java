package scenes;
import util.Colors;
import util.Util;

public class BackgroundStory {
    public static void characterSelectionMonologue(){
        Util.printHeaderPlayer();
        switch(Scenes.PLAYER_COURSE){
            case 1:
                System.out.println(Colors.BOLD + "\n\"I\'ve always loved solving tech problems, but the road ahead won\'t be\neasy. Let\'s see if I can handle college stress.\"" + Colors.RESET); break;
            case 2:
                System.out.println(Colors.BOLD + "\n\"Becoming a nurse is my dream, but it\'s going to take everything I\'ve\ngot to get there\"" + Colors.RESET); break;
            case 3:
                System.out.println(Colors.BOLD + "\n\"I want to protect others, but first I need to survive college. Let\'s\nsee if I can pass the test.\"" + Colors.RESET); break;
        }
        Util.sc.nextLine();
    }
    
    public static void firstBattleDoneMonologue(){
        Util.printHeaderPlayer();
        switch(Scenes.PLAYER_COURSE){
            case 1:
                System.out.println(Colors.BOLD + "\n\"I\'ve always been the go-to person when things break. But college? It\'s a\nwhole new level. This fight made me realize I need more than just tech skills. \nI need mental toughness to face what\'s coming.\"" + Colors.RESET); break;
            case 2:
                System.out.println(Colors.BOLD + "\n\"This fight reminds me of my first volunteer shift at a clinic. The pressure\nwas real, but so was my determination. Being a nurse means helping others,\nno matter the challenge.\"" + Colors.RESET); break;
            case 3:
                System.out.println(Colors.BOLD + "\n\"In high school, I stood up for what was right, even when it wasn\'t easy. Now\nI\'m here to learn how to protect others in more than just words. But first,\nI need to get through this degree.\"" + Colors.RESET); break;
        }
    }

    public static void postShopTutorialMonologue(){
        Util.printHeaderPlayer();
        switch(Scenes.PLAYER_COURSE){
            case 1:
                System.out.println(Colors.BOLD + "\n\"The tools I\'m buying here will be nothing compared to what I\'ll need later.\nBut it\'s a start. I want to create systems that change lives, not just debug code.\"" + Colors.RESET); break;
            case 2:
                System.out.println(Colors.BOLD + "\n\"Nursing is more than books and tests. It\'s about real-world impact. The tools\nI buy today will help me handle the real patients tomorrow.\"" + Colors.RESET); break;
            case 3:
                System.out.println(Colors.BOLD + "\n\"This degree will help me protect people. I need the right tools to handle both\nthe law and the chaos in this world.\"" + Colors.RESET); break;
        }
    }


}
