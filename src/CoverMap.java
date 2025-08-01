import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class CoverMap {

    int[] X = {0, 0, 1, 1, 1, -1, -1, -1};
    int[] Y = {1, -1, 0, 1, -1, 0, 1, -1};

    boolean GameOver = false;

    int tempX, tempY;

     void  logic() {
        if (CellMap.LEFT_CLICK && CellMap.mouseX >= CellMap.Offset && CellMap.mouseX <= CellMap.wight * CellMap.latticeLength + CellMap.Offset && CellMap.mouseY >=  3 * CellMap.Offset  + CellMap.latticeLength / 2 && CellMap.mouseY <= CellMap.height * CellMap.latticeLength + 3 * CellMap.Offset  + CellMap.latticeLength / 2){      // 左键事件
                CellMap.mouseX -= CellMap.Offset;
                CellMap.mouseY -= 3 * CellMap.Offset + CellMap.latticeLength / 2;
                tempX = (int) (CellMap.mouseX / CellMap.latticeLength) + 1;
                tempY = (int) (CellMap.mouseY / CellMap.latticeLength) + 1;

                if(CellMap.bombMap[tempX][tempY] == -1 && CellMap.gameState == 1) {
                    CellMap.coverMap[tempX][tempY] = -1;
                }else if(CellMap.coverMap[tempX][tempY] == 0 && CellMap.gameState == 1) {
                bfs(tempX, tempY);
            }
            CellMap.LEFT_CLICK = false;
        }else if(CellMap.LEFT_CLICK){
            if(CellMap.mouseX >= CellMap.wight * CellMap.latticeLength / 2 && CellMap.mouseX <= CellMap.wight * CellMap.latticeLength / 2 + CellMap.latticeLength / 2 * 3 && CellMap.mouseY >= CellMap.Offset/ 2 * 3 && CellMap.mouseY <= CellMap.Offset/ 2 * 3 + CellMap.latticeLength / 2 * 3){
                CellMap.reGame();

                GameWindow.reGameMusic();
                CellMap.mouseX = 0;
            }

        }

        if (CellMap.RIGHT_CLICK && CellMap.mouseX >= CellMap.Offset && CellMap.mouseX <= CellMap.wight * CellMap.latticeLength + CellMap.Offset && CellMap.mouseY >=  3 * CellMap.Offset  + CellMap.latticeLength / 2 && CellMap.mouseY <= CellMap.height * CellMap.latticeLength + 3 * CellMap.Offset  + CellMap.latticeLength / 2) {      // 右键事件
            CellMap.mouseX -= CellMap.Offset;
            CellMap.mouseY -= 3 * CellMap.Offset + CellMap.latticeLength / 2;
            tempX = (int) (CellMap.mouseX / CellMap.latticeLength) + 1;
            tempY = (int) (CellMap.mouseY / CellMap.latticeLength) + 1;



            if(CellMap.coverMap[tempX][tempY] == 0 && CellMap.hasFlag > 0 && CellMap.gameState == 1) {    // 未查旗状态
                CellMap.hasFlag--;
                CellMap.coverMap[tempX][tempY] = 1;
            }else if (CellMap.coverMap[tempX][tempY] == 1 && CellMap.gameState == 1){
                CellMap.hasFlag++;
                CellMap.coverMap[tempX][tempY] = 0;
            }else if (CellMap.coverMap[tempX][tempY] == -1 && CellMap.gameState == 1){
                int FlagCount = hasFlag(tempX, tempY);
                if(FlagCount == CellMap.bombMap[tempX][tempY]) {
                    for (int k = 0; k < X.length; k++) {
                        int newX = tempX + X[k];
                        int newY = tempY + Y[k];
                        if (newX >= 1 && newX <= CellMap.wight && newY >= 1 && newY <= CellMap.height) {
                            if (CellMap.coverMap[newX][newY] != 1) {
                                bfs(newX, newY);
                            }
                        }
                    }
                }
            }

            CellMap.RIGHT_CLICK = false;

        }
        if (isWin()) {
            //System.out.println("sound");
            CellMap.gameState = 3;


        }
        else if (isGameOver()) {
            CellMap.gameState = 2;
        }

        if(2 == CellMap.gameState) {
            showBomb();
        }
    }

    void paintMap(Graphics g) {
         logic();
        for (int i = 1; i <= CellMap.wight; i++) {
            for (int j = 1; j <= CellMap.height; j++) {
                g.drawImage(CellMap.getCoverCell(CellMap.coverMap[i][j]),
                        CellMap.Offset + (i - 1) * CellMap.latticeLength + 1,
                        3 * CellMap.Offset + (j - 1) * CellMap.latticeLength + 1 + CellMap.latticeLength / 2,
                        CellMap.latticeLength - 2,
                        CellMap.latticeLength - 2,
                        null
                );
            }
        }
        

        g.drawImage(CellMap.getNumber(CellMap.hasFlag/10),
                CellMap.Offset,
                CellMap.latticeLength,
                CellMap.latticeLength * 1,
                CellMap.latticeLength * 2,
                null
        );

        g.drawImage(CellMap.getNumber(CellMap.hasFlag%10),
                CellMap.Offset + CellMap.latticeLength * 1 + 10,
                CellMap.latticeLength,
                CellMap.latticeLength * 1,
                CellMap.latticeLength * 2,
                null
        );

        g.drawImage(CellMap.getPhoto(CellMap.gameState),
                CellMap.wight * CellMap.latticeLength / 2,
                CellMap.Offset/ 2 * 3 ,
                CellMap.latticeLength / 2 * 3,
                CellMap.latticeLength / 2 * 3,
                null
        );
    }



    void  bfs(int x, int y) {
        CellMap.coverMap[x][y] = -1;
        Queue<int[]> queue = new LinkedList<>();
        queue.add(new int[]{x, y});
        if(CellMap.bombMap[x][y] > 0) {
            CellMap.coverMap[x][y] = -1;
            return;
        }

        while (!queue.isEmpty()) {
            int[] temp = queue.poll();
            //System.out.println(temp[0] + " " + temp[1]);

            for (int i = 0; i < 8; i++) {
                int newX = temp[0] + X[i];
                int newY = temp[1] + Y[i];
                if (newX >= 1 && newX < CellMap.wight+1 && newY >= 1 && newY < CellMap.height+1 && CellMap.bombMap[newX][newY] == 0 && CellMap.coverMap[newX][newY] == 0) {
                    queue.add(new int[]{newX, newY});
                    CellMap.coverMap[newX][newY] = -1;
                }else if (newX >= 1 && newX < CellMap.wight+1 && newY >= 1 && newY < CellMap.height+1 && CellMap.bombMap[newX][newY] > 0 && CellMap.coverMap[newX][newY] == 0) {
                    CellMap.coverMap[newX][newY] = -1;
                }
            }

        }

    }

    int hasFlag(int i, int j) {
         int FlagCount = 0;
         for (int k = 0; k < X.length; k++) {
             int newX = i + X[k];
             int newY = j + Y[k];
             if (newX >= 1 && newX <= CellMap.wight && newY >= 1 && newY <= CellMap.height) {
                 if (CellMap.coverMap[newX][newY] == 1) {
                     FlagCount++;
                 }
             }
         }
         return FlagCount;
    }

    boolean isGameOver() {
         for (int i = 1; i <= CellMap.wight; i++) {
             for (int j = 1; j <= CellMap.height; j++) {
                 if (CellMap.coverMap[i][j] == -1 && CellMap.bombMap[i][j] == -1) {
                     //System.out.println("Game Over!");
                     return true;
                 }
             }
         }
         return false;
    }

    boolean isWin(){
         for (int i = 1; i <= CellMap.wight; i++) {
             for (int j = 1; j <= CellMap.height; j++) {
                 if (CellMap.coverMap[i][j] == -1 && CellMap.bombMap[i][j] == -1) {
                     return false;
                 }
                 if (CellMap.coverMap[i][j] != -1 && CellMap.bombMap[i][j] != -1) {
                     return false;
                 }
             }
         }
         CellMap.gameState = 3;
         return true;
    }

    void  showBomb(){
         while (!CellMap.bombAddress.isEmpty()){
             int[] temp = CellMap.bombAddress.poll();
             CellMap.coverMap[temp[0]][temp[1]] = -1;
         }

    }
}
