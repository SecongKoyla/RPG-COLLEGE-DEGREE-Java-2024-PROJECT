import scenes.Scenes;
import util.Util;

public class Main {

    // MAIN
 
    public static void main(String[] args) {


        // FIRST SCENE
        Scenes.firstScene();

        // SECOND SCENE
        Scenes.secondScene();

        // THIRD SCENE
        Scenes.thirdScene();
        
        //FOURTH SCENE
        Scenes.fourthScene();

        //TUTORIAL
        Scenes.showMapTutorial(Scenes.player, Scenes.player.getPlayerName());

        //START GAME
        Util.showMap(Scenes.player);


    }

}
