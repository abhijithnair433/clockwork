package entity;



import java.util.Random;

import main.GamePanel;

public class NPC_OldMan extends Entity{

    public NPC_OldMan(GamePanel gp){
        super(gp);

        direction = "down";
        speed = 1;

        getImage();
        setDialogue();

    }
     public void getImage(){

        up1 = setup("/npc/oldman_up_1");
        up2 = setup("/npc/oldman_up_2");
        down1 = setup("/npc/oldman_down_1");
        down2 = setup("/npc/oldman_down_2");
        left1 = setup("/npc/oldman_left_1");
        left2 = setup("/npc/oldman_left_2");
        right1 = setup("/npc/oldman_right_1");
        right2 = setup("/npc/oldman_right_2");
    }

    public void setDialogue(){
        dialogue[0] = "hello new guy im habibi";
        dialogue[1] = "good day for fishin isnt it!!";
        dialogue[2] = "TAXES am i right??!!";
    }

    @Override
    public void setAction(){
        actionLockCounter++;

        if(actionLockCounter > 75){

        Random random = new Random();
        int i = random.nextInt(100) + 1;

        if( i <= 25){
            direction = "up";
        }
        if(i > 25 && i <= 50){
            direction = "down";
        }
        if(i > 50 && i<= 75){
            direction = "right";
        }
        if(i > 75 && i <= 100){
            direction = "left";
        }

        actionLockCounter = 0;

        }
        
    }
    @Override
    public void speak(){
       super.speak();
    }
}
