package main;

import javax.swing.JPanel;

import entity.Entity;
import entity.Player;
import object.SuperObject;
import tile.TileManager;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;

public class GamePanel extends JPanel implements Runnable {

    final int originalTileSize = 16;
    final int scale = 3;

    public final int tileSize = originalTileSize * scale; //16 x 3 = 48
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol; //768 px
    public final int screenHeight = tileSize * maxScreenRow; //576 px

    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    

    int fps = 60;

    TileManager tileM = new TileManager(this);
    public KeyHandler keyH = new KeyHandler(this);
    Sound music = new Sound();
    public UI ui = new UI(this);

    public CollisionChecker cChecker = new CollisionChecker(this);
    public AssetSetter aSetter = new AssetSetter(this);
    Thread gameThread;
    public Player player = new Player(this, keyH);
    public SuperObject obj[] = new SuperObject[10];
    public Entity npc[] = new Entity[10];


    //gamestate

    public int gameState;
    public final int playState = 1;
    public final int pauseState = 2;
    public final int dialogueState = 3;




public GamePanel() {

    this.setPreferredSize(new Dimension(screenWidth, screenHeight));
    this.setBackground(Color.black);
    this.setDoubleBuffered(true);
    this.addKeyListener(keyH);
    this.setFocusable(true);
}

public void setUpGame() {

    aSetter.setObject();
    aSetter.setNPC();
    playMusic(0);
    gameState = playState;
}

public void startGameThread() {

    gameThread = new Thread(this);
    gameThread.start();
}

@Override
public void run() {


    double drawInterval = 1000000000 / fps; // 0.01666 seconds
    double delta = 0;
    long lastTime = System.nanoTime();
    long currentTime = 0;
    long timer = 0;
    int drawCount = 0;

    while(gameThread != null){

        currentTime = System.nanoTime();

        delta += (currentTime - lastTime) / drawInterval;
        timer += (currentTime - lastTime);
        lastTime = currentTime;

        if(delta >= 1){
            // updates the information 
        update();
        // draws the updated information on screen
        repaint();

        delta--;
        drawCount++;
        }
        if(timer >= 1000000000){
            System.out.println("fps:" + drawCount);
            drawCount = 0;
            timer = 0;
        }

        
        
    }
}

public void update() {

    //player shit
if(gameState == playState){
    player.update();

    for(int i = 0; i < npc.length; i++){
    if(npc[i] != null){
        npc[i].update();
    }
}
}
    //npc update shit

if(gameState == pauseState){
    //to-do
}
 

}

public void paintComponent(Graphics g) {

    super.paintComponent(g);

    Graphics2D g2 = (Graphics2D)g;

    //debug
    long drawstart = 0;
    if(keyH.checkDrawTime == true){

        drawstart = System.nanoTime();
    }


    //draws tiles
    tileM.draw(g2);

    //draws the objects
    for(int i = 0; i < obj.length; i++){
        if(obj[i] != null){
            obj[i].draw(g2, this);
        }

    }
    //npc
    for(int i = 0; i< npc.length; i++){
        if(npc[i] != null){
            npc[i].draw(g2);
        }
    }
    //draws the player
    player.draw(g2);

    long drawend = System.nanoTime();
    long timePassed = drawend - drawstart;

   //debug
    if(keyH.checkDrawTime == true){
        g2.setColor(Color.white);
        g2.drawString("drawtime:" + timePassed, 10, 400);
        System.out.println("drawtime:" + timePassed);
    }

    //draw the UI
    ui.draw(g2);


    g2.dispose();
}
public void playMusic(int i){
    music.setFile(i);
    music.play();
    music.loop();
}
public void stopMusic(){
    music.stop();
}

}
