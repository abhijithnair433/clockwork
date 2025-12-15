package main;

import entity.NPC_OldMan;
import object.OBJ_Door;
import object.OBJ_Key;
import object.OBJ_chest;

public class AssetSetter {

    GamePanel gp;

    public AssetSetter(GamePanel gp){

        this.gp = gp;

    }
    public void setObject(){
        gp.obj[0] = new OBJ_Key(gp);
        gp.obj[0].worldX = 47 * gp.tileSize;
        gp.obj[0].worldY = 3 * gp.tileSize;


        gp.obj[1] = new OBJ_Door(gp);
        gp.obj[1].worldX = 3 * gp.tileSize;
        gp.obj[1].worldY = 37 * gp.tileSize;


        gp.obj[2] = new OBJ_chest(gp);
        gp.obj[2].worldX = 3 * gp.tileSize;
        gp.obj[2].worldY = 35 * gp.tileSize;
    }
    public void setNPC(){

        gp.npc[0] = new NPC_OldMan(gp);
        gp.npc[0].worldX = 21 * gp.tileSize;
        gp.npc[0].worldY = 21 * gp.tileSize;

    }

}
