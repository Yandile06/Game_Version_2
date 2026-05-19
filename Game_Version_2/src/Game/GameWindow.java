package Game;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class GameWindow extends Pane {
	
	//Scalling
	final int OriginalTileSize=16;
	final int scale=3;
	public final int  TileSize=OriginalTileSize*scale;
	final int ScreenRows=12;
	final int ScreenCols=16;
	
	final int ScreenWidth=ScreenCols*TileSize;
	final int ScreenHeight=ScreenRows*TileSize;
	
	public Canvas canvas= new Canvas(ScreenWidth,ScreenHeight);
	private GraphicsContext gc;
	
	int Playerx=100;
	int PLyerY=100;
	
	public GameWindow() {
		
		this.setWidth(ScreenWidth);
		this.setHeight(ScreenHeight);
		this.getChildren().add(canvas);
		gc=canvas.getGraphicsContext2D();
		this.setFocusTraversable(true);
		this.requestFocus();
		DrawBackground();
		Draw();
	}
	 public void DrawBackground()
	 {
		 gc.setFill(Color.BLACK);
		 gc.fillRect(0, 0, ScreenWidth, ScreenHeight);
		
	 }
	 
	 public void Draw()
	 {
		 
		 gc.setFill(Color.WHITE);
		 gc.fillRect(Playerx,PLyerY,TileSize,TileSize);
		 
	 }

}
