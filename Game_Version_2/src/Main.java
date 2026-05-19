import Game.GameWindow;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * 
 *  @author :Tundzi_SYO_224082262
 * @version : 2.0
 * 
 */

// This Version  creates A player Block and initializes the the position  to test the block 
//That will be Occupied By the player
public class Main extends Application {
 
	public static void main(String[] args)
	{
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		
		GameWindow gw= new GameWindow();
		
		Scene scene= new Scene(gw);
		
		primaryStage.setTitle("2D Game Version 2.0");
		primaryStage.setScene(scene);
		primaryStage.show();
		
		gw.requestFocus();
		
	}
}
