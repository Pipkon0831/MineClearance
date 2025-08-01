import java.util.Random;

public class BombRay {

    Random rd = new Random();
    int[] X = {0, 0, 1, 1, 1, -1, -1, -1};
    int[] Y = {1, -1, 0, 1, -1, 0, 1, -1};


    int x, y;

        {
            int count = 0;
            while (count < CellMap.count){

                int[] pos = new int[2];
                pos[0] = rd.nextInt(CellMap.wight) + 1;
                pos[1] = rd.nextInt(CellMap.height) + 1;

                if (CellMap.bombMap[pos[0]][pos[1]] != -1){  //判断是否已经有炸弹。避免重复放置炸弹
                    CellMap.bombMap[pos[0]][pos[1]] = -1;
                    count++;
                    CellMap.bombAddress.add(pos);
                    //System.out.println(count + " " + pos[0] + " " + pos[1]);
                }

            }
            updateBombMap();

        }

    void updateBombMap() {
        for (int i = 1; i <= CellMap.wight; i++) {
            for (int j = 1; j <= CellMap.height; j++) {
                if (CellMap.bombMap[i][j] != -1) {
                    int bombCount = 0;
                    for (int k = 0; k < X.length; k++) {
                        int newX = i + X[k];
                        int newY = j + Y[k];
                        if (newX >= 1 && newX <= CellMap.wight && newY >= 1 && newY <= CellMap.height) {
                            if (CellMap.bombMap[newX][newY] == -1) {
                                bombCount++;
                            }
                        }
                    }
                    CellMap.bombMap[i][j] = bombCount;
                }
            }
        }
    }

}



