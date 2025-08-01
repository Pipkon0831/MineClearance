import java.awt.*;

public class PaintMap {

    BombRay bomb = new BombRay();


    void paintMap(Graphics g) {
        g.setColor(Color.decode("#39C5BB"));


        for (int i = 0; i <= CellMap.wight; i++) {
            g.drawLine(CellMap.Offset + i * CellMap.latticeLength,
                    3 * CellMap.Offset + CellMap.latticeLength / 2,
                    CellMap.Offset + i * CellMap.latticeLength,
                    3 * CellMap.Offset + CellMap.height * CellMap.latticeLength + CellMap.latticeLength / 2);
        }

        for (int i = 0; i <= CellMap.height; i++) {
            g.drawLine(CellMap.Offset,
                    3 * CellMap.Offset + i * CellMap.latticeLength + CellMap.latticeLength / 2,
                    CellMap.Offset + CellMap.wight * CellMap.latticeLength,
                    3 * CellMap.Offset + i * CellMap.latticeLength + CellMap.latticeLength / 2) ;
        }

        for (int i = 1; i <= CellMap.wight; i++) {
            for (int j = 1; j <= CellMap.height; j++) {
                    g.drawImage(CellMap.getCell(CellMap.bombMap[i][j]),
                            CellMap.Offset + (i - 1) * CellMap.latticeLength + 1,
                            3 * CellMap.Offset + (j - 1) * CellMap.latticeLength + 1 + CellMap.latticeLength / 2,
                            CellMap.latticeLength - 2,
                            CellMap.latticeLength - 2,
                            null
                    );
        }

    }
}
}
