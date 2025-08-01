import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

public class GameWindow extends JFrame {


    int wight = 2 * CellMap.Offset + CellMap.wight * CellMap.latticeLength;
    int height = 4 * CellMap.Offset + CellMap.wight * CellMap.latticeLength + CellMap.latticeLength;

    Image bottomCanvas = null;

    PaintMap pm = new PaintMap();
    CoverMap cm = new CoverMap();

    void launch(){

        this.setTitle("扫雷，按ESC键可以调整难度");
        this.setVisible(true);
        this.setSize(wight,height);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                if(e.getButton() == 1){
                    CellMap.mouseX = e.getX();
                    CellMap.mouseY = e.getY();
                    CellMap.LEFT_CLICK = true;
                }

                if(e.getButton() == 3){
                    CellMap.mouseX = e.getX();
                    CellMap.mouseY = e.getY();
                    CellMap.RIGHT_CLICK = true;
                }

            }
        });

        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
                    showCustomWindow();
                }
            }
        });


        while(true){                         //循环绘制地图，防止初次绘制时卡顿
            this.repaint();
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            if (CellMap.gameState == 3 && CellMap.sound) {  // 检测游戏状态，若游戏胜利，播放音乐
                WinMusic();
                CellMap.sound = false;
            }

            if (CellMap.gameState == 2 && CellMap.sound) {  // 检测游戏状态，若游戏胜利，播放音乐
                LoseMusic();
                CellMap.sound = false;
            }
        }

    }

    @Override
    public void paint(Graphics g) {

        bottomCanvas = this.createImage(wight, height);
        Graphics bg = bottomCanvas.getGraphics();

        pm.paintMap(bg);
        cm.paintMap(bg);


        g.drawImage(bottomCanvas, 0, 0, this);
    }

    // 显示自定义窗口
    private void showCustomWindow() {
        JDialog customDialog = new JDialog(this, "设置", true);
        customDialog.setLayout(new FlowLayout());

        // 创建四个按钮
        JButton btnEasy = new JButton("简单");
        JButton btnNormal = new JButton("普通");
        JButton btnHard = new JButton("困难");
        JButton btnIntro = new JButton("简介");

        // 添加按钮的点击事件逻辑
        btnEasy.addActionListener(e -> {
            CellMap.wight = 9;
            CellMap.height = 9;
            CellMap.count = 10;
            updateGameSettings();
        });

        btnNormal.addActionListener(e -> {
            CellMap.wight = 16;
            CellMap.height = 16;
            CellMap.count = 40;
            updateGameSettings();
        });

        btnHard.addActionListener(e -> {
            CellMap.wight = 30;
            CellMap.height = 16;
            CellMap.count = 99;
            updateGameSettings();
        });

        btnIntro.addActionListener(e -> showIntroduction()); // 显示简介

        // 将按钮添加到窗口中
        customDialog.add(btnEasy);
        customDialog.add(btnNormal);
        customDialog.add(btnHard);
        customDialog.add(btnIntro);

        customDialog.pack();
        customDialog.setLocationRelativeTo(this);
        customDialog.setVisible(true);
    }

    // 更新游戏设置并重新开始游戏
    private void updateGameSettings() {
         wight = 2 * CellMap.Offset + CellMap.wight * CellMap.latticeLength;
         height = 4 * CellMap.Offset + CellMap.height * CellMap.latticeLength + CellMap.latticeLength;

        this.setSize(wight, height);
        this.revalidate();
        this.repaint();

        CellMap.reGame();
    }

    // 显示简介
    private void showIntroduction() {
        JOptionPane.showMessageDialog(this, "简易扫雷游戏\n 组员：王兆君、杨宁、翁鹏、王浩");
    }

    private void WinMusic() {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("image/Win.wav").getAbsoluteFile());
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void LoseMusic() {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("image/bakayaru.wav").getAbsoluteFile());
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static void reGameMusic() {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File("image/Ciallo.wav").getAbsoluteFile());
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }




    public static void main(String[] args) {
        GameWindow gw = new GameWindow();
        gw.launch();
    }

}