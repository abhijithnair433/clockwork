package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;




// import java.awt.Color;
import main.GamePanel;
import main.KeyHandler;

public class Player extends Entity{

    GamePanel gp;
    KeyHandler keyH;

    public final int screenX;
    public final int screenY;
    int haskey = 0;

    public Player(GamePanel gp, KeyHandler keyH){
        super(gp);
        this.gp = gp;
        this.keyH = keyH;

        screenX = gp.screenWidth / 2 - (gp.tileSize / 2);
        screenY = gp.screenHeight / 2 - (gp.tileSize / 2);

        solidArea = new Rectangle();
        solidArea.x =  (int)(gp.tileSize * 0.17); // 48 * 0.17 = 8.16
        solidArea.y = (int)(gp.tileSize * 0.35);// 48 * 0.35 = 16.8
        solidAreaDefaultX = solidArea.x;
        solidAreaDefaultY = solidArea.y;
        solidArea.height = (int)(gp.tileSize * 0.67);// 48 * 0.67 = 32.16
        solidArea.width = (int)(gp.tileSize * 0.67);// 48 * 0.67 = 32.16

        

        setDefaultValue();
        getPlayerImage();
    }
    public void setDefaultValue(){
        worldX = gp.tileSize * 25 ;
        worldY = gp.tileSize * 25 ;
        speed = 4;
        direction = "down";
    }
    public void getPlayerImage(){

        up1 = setup("/player/walk_up_1");
        up2 = setup("/player/walk_up_2");
        down1 = setup("/player/walk_down_1");
        down2 = setup("/player/walk_down_2");
        left1 = setup("/player/walk_left_1");
        left2 = setup("/player/walk_left_2");
        right1 = setup("/player/walk_right_1");
        right2 = setup("/player/walk_right_2");
    }
    

    // this gets called 60 times per second
    public void update(){
    
    if(keyH.upPressed == true || keyH.downPressed == true || keyH.leftPressed == true || keyH.rightPressed == true){

            if(keyH.upPressed == true){
        direction = "up";
        
    }
    if(keyH.downPressed == true){
        direction = "down";
        
    }
    if(keyH.leftPressed == true){
        direction = "left";
        
    }
    if(keyH.rightPressed == true){
        direction = "right";
        
    }
    // collision checker
    collisionOn = false;
    gp.cChecker.checkTile(this);

    //obj collision checker
    int objIndex = gp.cChecker.checkObject(this, true);
    pickUpObject(objIndex);

    //npc collision cheker
    int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
    interactNPC(npcIndex);


    if(collisionOn == false){
        switch (direction) {
            case "up":
            worldY -= speed;
                break;
            case "down":
            worldY += speed;
                break;
            case "left":
            worldX -= speed;
                break;
            case "right":
            worldX += speed;
                break;
        }
    }
        spriteCounter++;
        if(spriteCounter > 14){
            if(spriteNum == 1){
                spriteNum = 2;
            }
            else if(spriteNum == 2){
                spriteNum = 1;
            }
            spriteCounter = 0;
        }

    }
        
    }

    public void pickUpObject( int i){

        if(i != 999){
            String objName = gp.obj[i].name;
            
            switch (objName) {

                case "key":
                haskey++;
                gp.obj[i] = null;
                System.out.println(haskey);
                break;

                case "Door":
                System.out.println(haskey);
                if(haskey > 0){
                    gp.obj[i] = null;
                    haskey--;
                    System.out.println(haskey);
                }
                break;
            
            }
        }

    }
    public void interactNPC(int i){
        if(i != 999){
            if(gp.keyH.interactPressed == true){
                gp.gameState = gp.dialogueState;
                gp.npc[i].speak();
            }
            
        }
        gp.keyH.interactPressed = false;
    }
    public void draw(Graphics2D g2){

        // g2.setColor(Color.white);
        // g2.fillRect(x, y, gp.tileSize, gp.tileSize);

        BufferedImage image = null;

        switch(direction){
            case "up":
            if (spriteNum == 1){
                image = up1;
            }
             if (spriteNum == 2){
                image = up2;
            }
                break;
            case "down":
             if (spriteNum == 1){
                image = down1;
            }
            if (spriteNum == 2){
                image = down2;
            }
                break;
            case "left":
            if (spriteNum == 1){
                image = left1;
            }
            if (spriteNum == 2){
                image = left2;
            }
                break;
            case "right":
            if (spriteNum == 1){
                image = right1;
            }
            if (spriteNum == 2){
                image = right2;
            }
                break;
        }
        g2.drawImage(image, screenX, screenY, null);
        g2.setColor(Color.red);
        g2.drawRect(screenX + solidArea.x, screenY + solidArea.y, solidArea.width, solidArea.height);
    }
}
