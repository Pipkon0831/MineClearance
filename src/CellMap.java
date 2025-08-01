import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class CellMap {

    static int wight = 11;  // 地图宽度
    static int height = 11;  // 地图高度
    static int count = 10;  // 雷数


    static int Offset = 36;  // 偏移量
    static int latticeLength = 40;  // 格子边长

    static boolean LEFT_CLICK = false;  // 鼠标左键按下
    static boolean RIGHT_CLICK = false;  // 鼠标右键按下

    static int mouseX = 0;  // 鼠标位置
    static int mouseY = 0;  // 鼠标位置

    static int hasFlag = count;  // 旗子数量


    static int[][] bombMap = new int[wight+2][height+2];  // 地图数组,存储格子状态  ->  -1 为雷 其余数字为周围雷数
    static int[][] coverMap = new int[wight+2][height+2];  // 地图数组,存储格子点击   ->  -1 空，0覆盖， 1 插旗

    static Queue<int[]> bombAddress = new LinkedList<>();


    static int gameState = 1;  // 游戏状态 1 游戏进行中 2 游戏失败 3 游戏胜利

    static  boolean sound = true;  // 声音开关


    //static Image cell = Toolkit.getDefaultToolkit().getImage("image/Bomb.png");  // 雷图片

    public static Image getCell(int x) {
        Image img;

        switch (x){
            case 0:
                img = Toolkit.getDefaultToolkit().getImage("image/TileEmpty.png");
                break;
            case 1:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile1.png");
                break;
            case 2:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile2.png");
                break;
            case 3:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile3.png");
                break;
            case 4:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile4.png");
                break;
            case 5:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile5.png");
                break;
            case 6:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile6.png");
                break;
            case 7:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile7.png");
                break;
            case 8:
                img = Toolkit.getDefaultToolkit().getImage("image/Tile8.png");
                break;
                   default:
                if(gameState == 2){
                    img = Toolkit.getDefaultToolkit().getImage("image/TileExploded.png");
                }else {
                    img = Toolkit.getDefaultToolkit().getImage("image/Bomb.png");
                }

        }
        return img;

    }  // 底层格子图片

    public static Image getCoverCell(int x) {
        Image img;

        switch (x){
            case 0:
                img = Toolkit.getDefaultToolkit().getImage("image/TileUnknown.png");
                break;
            case 1:
                img = Toolkit.getDefaultToolkit().getImage("image/TileFlag.png");
                break;
            default:
                img = null;
        }

        return img;
    }  // 覆盖层图片

    public static Image getNumber(int x) {
        Image img;

        switch (x){
            case 0:
                img = Toolkit.getDefaultToolkit().getImage("image/zero.png");
                break;
            case 1:
                img = Toolkit.getDefaultToolkit().getImage("image/one.png");
                break;
            case 2:
                img = Toolkit.getDefaultToolkit().getImage("image/two.png");
                break;
            case 3:
                img = Toolkit.getDefaultToolkit().getImage("image/three.png");
                break;
            case 4:
                img = Toolkit.getDefaultToolkit().getImage("image/four.png");
                break;
            case 5:
                img = Toolkit.getDefaultToolkit().getImage("image/five.png");
                break;
            case 6:
                img = Toolkit.getDefaultToolkit().getImage("image/six.png");
                break;
            case 7:
                img = Toolkit.getDefaultToolkit().getImage("image/seven.png");
                break;
            case 8:
                img = Toolkit.getDefaultToolkit().getImage("image/eight.png");
                break;
            default:
                img = Toolkit.getDefaultToolkit().getImage("image/nine.png");
        }

        return img;
    }  // 数字图片

    public static Image getPhoto(int x) {
        Image img = null;

        switch (x){
            case 1:
                img = Toolkit.getDefaultToolkit().getImage("image/Gaming.png");
                break;
            case 2:
                img = Toolkit.getDefaultToolkit().getImage("image/filed.png");
                break;
            case 3:
                img = Toolkit.getDefaultToolkit().getImage("image/Win.png");
                break;
        }
        return img;
    }  // 游戏状态图片




    static void reGame(){
        gameState = 1;
        bombMap = new int[wight+2][height+2];
        coverMap = new int[wight+2][height+2];
        bombAddress = new LinkedList<>();
        hasFlag = count;
        BombRay b = new BombRay();
        sound = true;
    }    // 重新开始游戏
}
