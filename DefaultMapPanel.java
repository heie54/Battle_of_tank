package MyGame19;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

//预备用于加载地图的类，对应固定的地图名字
public class DefaultMapPanel extends JPanel
{
    JButton backButton=null;
    JButton stage1 = null;
    JButton stage2 = null;
    JButton stage3=null;
    JButton stage4=null;
    BufferedWriter bw = null;
    public DefaultMapPanel(Game game)
    {
        Game.cardPanel.add(this,"defaultMap");
        this.setBackground(new Color(30, 30, 50));
        this.setLayout(null);
        loadMap();
        drawUI();
        configureMethodButton(game);
    }
    public void configureMethodButton(Game game)
    {
        stage1.addActionListener(e->{
            Game.formerFile="defaultMap01.txt";
            game.startGame("2");
        });
        stage2.addActionListener(e->{
            Game.formerFile="defaultMap02.txt";
            game.startGame("2");
        });
        stage3.addActionListener(e->
        {
            Game.formerFile="defaultMap03.txt";
            game.startGame("2");
        });
        stage4.addActionListener(e->
        {
            Game.formerFile="defaultMap04.txt";
            game.startGame("2");
        });

        backButton.addActionListener(e->
        {
            game.backToStartPanelFromOthers();
        });
    }
    public void drawUI()
    {
        stage1 = new JButton("第一关");
        stage1.setFont(new Font("微软雅黑", Font.BOLD, 16));
        stage1.setBackground(Color.PINK);
        stage1.setForeground(Color.BLACK);
        stage1.setFocusPainted(false);
        stage1.setBounds(50, 50, 150, 40); // 设置位置和大小
        this.add(stage1);

        stage2 = new JButton("第二关");
        stage2.setFont(new Font("微软雅黑", Font.BOLD, 16));
        stage2.setBackground(Color.PINK);
        stage2.setForeground(Color.BLACK);
        stage2.setFocusPainted(false);
        stage2.setBounds(250, 50, 150, 40); // 设置位置和大小
        this.add(stage2);

        stage3 = new JButton("第三关");
        stage3.setFont(new Font("微软雅黑", Font.BOLD, 16));
        stage3.setBackground(Color.PINK);
        stage3.setForeground(Color.BLACK);
        stage3.setFocusPainted(false);
        stage3.setBounds(450, 50, 150, 40); // 设置位置和大小
        this.add(stage3);

        stage4 = new JButton("第四关");
        stage4.setFont(new Font("微软雅黑", Font.BOLD, 16));
        stage4.setBackground(Color.PINK);
        stage4.setForeground(Color.BLACK);
        stage4.setFocusPainted(false);
        stage4.setBounds(650, 50, 150, 40); // 设置位置和大小
        this.add(stage4);

        backButton = new JButton("返回主菜单");
        backButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        backButton.setBackground(new Color(200, 100, 100));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBounds(1020, 300, 150, 40); // 设置位置和大小
        this.add(backButton);
    }
    public void loadMap()
    {

        try {
            bw = new BufferedWriter(new FileWriter("defaultMap01.txt"));
            bw.write("0\n" + "650 625 B\n" + "450 475 B\n" + "250 300 B\n" + "450 625 B\n" + "250 475 B\n" + "675 125 B\n" + "475 25 H\n" + "250 625 B\n" + "675 300 B\n" + "475 125 B\n" + "475 200 0\n" + "675 475 B\n" + "475 300 B\n" + "275 125 B\n" +
                    "475 375 0\n" + "675 625 B\n" + "475 475 B\n" + "275 300 B\n" + "475 550 0\n" + "475 625 B\n" + "275 475 B\n" + "700 125 B\n" + "275 625 B\n" + "700 300 B\n" + "500 125 B\n" + "700 475 B\n" + "500 300 B\n" + "300 125 B\n" + "700 625 B\n" +
                    "500 475 B\n" + "300 300 B\n" + "500 625 B\n" + "300 475 B\n" + "725 125 B\n" + "300 625 B\n" + "725 300 B\n" + "525 125 B\n" + "725 475 B\n" + "525 300 B\n" + "325 125 B\n" + "725 625 B\n" + "525 475 B\n" + "325 300 B\n" + "125 125 B\n" + "525 625 B\n" +
                    "325 475 B\n" + "750 125 B\n" + "125 300 B\n" + "325 625 B\n" + "750 300 B\n" + "125 475 B\n" + "550 125 B\n" + "125 625 B\n" + "750 475 B\n" + "550 300 B\n" + "350 125 B\n" + "750 625 B\n" + "550 475 B\n" + "350 300 B\n" + "150 125 B\n" + "550 625 B\n" + "350 475 B\n" + "775 125 B\n" +
                    "150 300 B\n" + "350 625 B\n" + "775 300 B\n" + "150 475 B\n" + "575 125 B\n" + "150 625 B\n" + "775 475 B\n" + "575 300 B\n" + "375 125 B\n" + "775 625 B\n" + "575 475 B\n" + "375 300 B\n" + "175 125 B\n" + "575 625 B\n" + "375 475 B\n" + "800 125 B\n" + "175 300 B\n" + "375 625 B\n" + "800 300 B\n" + "175 475 B\n" + "600 125 B\n" + "175 625 B\n" + "800 475 B\n" + "600 300 B\n" + "400 125 B\n" + "800 625 B\n" + "600 475 B\n" + "400 300 B\n" + "200 125 B\n" + "600 625 B\n" + "400 475 B\n" + "825 125 B\n" + "200 300 B\n" + "400 625 B\n" + "825 300 B\n" + "200 475 B\n" + "625 125 B\n" + "200 625 B\n" + "825 475 B\n" + "625 300 B\n" + "425 125 B\n" + "825 625 B\n" + "625 475 B\n" + "425 300 B\n" + "225 125 B\n" + "625 625 B\n" + "425 475 B\n" + "225 300 B\n" + "425 625 B\n" + "225 475 B\n" + "650 125 B\n" + "225 625 B\n" + "650 300 B\n" + "450 125 B\n" + "650 475 B\n" + "450 300 B\n" + "250 125 B\n");
//            bw = new BufferedWriter(new FileWriter("defaultMap02.txt"));
//            bw.write("0\n" + "50 25 B\n" + "875 50 B\n" + "875 75 B\n" + "250 525 B\n" + "250 550 B\n" + "675 200 B\n" + "675 225 B\n" + "675 400 B\n" + "675 425 B\n" + "875 650 B\n" + "475 300 B\n" + "475 325 B\n" +
//                    "50 700 B\n" + "475 350 B\n" + "50 725 B\n" + "275 175 B\n" + "475 375 B\n" + "75 25 B\n" + "900 50 B\n" + "75 50 B\n" + "275 500 B\n" + "275 525 B\n" +
//                    "700 200 B\n" + "700 425 B\n" + "700 450 B\n" + "900 650 B\n" + "900 675 B\n" + "500 300 B\n" + "75 675 B\n" + "500 325 B\n" + "75 700 B\n" + "500 350 B\n" +
//                    "300 175 B\n" + "500 375 B\n" + "925 25 B\n" + "300 200 B\n" + "925 50 B\n" +
//                    "100 50 B\n" + "100 75 B\n" + "300 500 B\n" + "100 325 0\n" + "725 175 B\n" + "725 200 B\n" + "525 50 H\n" +
//                    "725 475 B\n" + "925 675 B\n" + "525 300 B\n" + "100 675 B\n" + "925 700 B\n" + "525 325 B\n" + "525 350 B\n" + "950 0 B\n" +
//                    "525 375 B\n" + "950 25 B\n" + "325 200 B\n" + "125 75 B\n" + "125 100 B\n" + "325 475 B\n" + "325 500 B\n" + "750 150 B\n" + "750 175 B\n" + "750 475 B\n" + "125 650 B\n" + "550 300 B\n" + "750 500 B\n" + "950 700 B\n" + "550 325 B\n" + "750 525 B\n" + "550 350 B\n" + "975 0 B\n" + "550 375 B\n" + "350 225 B\n" + "150 100 B\n" + "350 450 B\n" + "350 475 B\n" + "775 125 B\n" + "775 150 B\n" + "150 625 B\n" + "575 275 B\n" + "150 650 B\n" + "575 300 B\n" +
//                    "975 700 B\n" + "575 325 B\n" + "775 525 B\n" + "975 725 B\n" + "575 350 B\n" + "775 550 B\n" + "575 375 B\n" + "375 225 B\n" + "375 250 B\n" + "175 100 B\n" + "175 125 B\n" + "375 425 B\n" + "375 450 B\n" + "800 125 B\n" + "175 600 B\n" + "600 250 B\n" + "175 625 B\n" + "600 275 B\n" + "800 550 B\n" + "600 375 B\n" + "800 575 B\n" + "800 600 B\n" + "400 250 B\n" + "400 275 B\n" + "200 125 B\n" + "200 150 B\n" + "0 0 B\n" + "400 400 B\n" + "400 425 B\n" + "825 100 B\n" + "825 125 B\n" + "400 575 0\n" + "200 575 B\n" + "200 600 B\n" + "625 250 B\n" + "625 375 B\n" + "625 400 B\n" + "825 600 B\n" + "825 625 B\n" + "425 275 B\n" + "225 150 B\n" + "0 725 B\n" + "425 375 B\n" + "625 575 0\n" + "25 0 B\n" + "425 400 B\n" + "25 25 B\n" + "850 75 B\n" + "850 100 B\n" + "850 300 0\n" + "225 550 B\n" + "225 575 B\n" + "650 225 B\n" + "650 250 B\n" + "650 400 B\n" + "850 625 B\n" + "450 275 B\n" + "450 300 B\n" + "250 150 B\n" + "25 725 B\n" + "250 175 B\n" + "450 375 B");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        try {
            bw = new BufferedWriter(new FileWriter("defaultMap02.txt"));
            bw.write("0\n" + "50 25 B\n" + "875 50 B\n" + "875 75 B\n" + "250 525 B\n" + "250 550 B\n" + "675 200 B\n" + "675 225 B\n" + "675 400 B\n" + "675 425 B\n" + "875 650 B\n" + "475 300 B\n" + "475 325 B\n" +
                    "50 700 B\n" + "475 350 B\n" + "50 725 B\n" + "275 175 B\n" + "475 375 B\n" + "75 25 B\n" + "900 50 B\n" + "75 50 B\n" + "275 500 B\n" + "275 525 B\n" +
                    "700 200 B\n" + "700 425 B\n" + "700 450 B\n" + "900 650 B\n" + "900 675 B\n" + "500 300 B\n" + "75 675 B\n" + "500 325 B\n" + "75 700 B\n" + "500 350 B\n" +
                    "300 175 B\n" + "500 375 B\n" + "925 25 B\n" + "300 200 B\n" + "925 50 B\n" +
                    "100 50 B\n" + "100 75 B\n" + "300 500 B\n" + "100 325 0\n" + "725 175 B\n" + "725 200 B\n" + "525 50 H\n" +
                    "725 475 B\n" + "925 675 B\n" + "525 300 B\n" + "100 675 B\n" + "925 700 B\n" + "525 325 B\n" + "525 350 B\n" + "950 0 B\n" +
                    "525 375 B\n" + "950 25 B\n" + "325 200 B\n" + "125 75 B\n" + "125 100 B\n" + "325 475 B\n" + "325 500 B\n" + "750 150 B\n" + "750 175 B\n" + "750 475 B\n" + "125 650 B\n" + "550 300 B\n" + "750 500 B\n" + "950 700 B\n" + "550 325 B\n" + "750 525 B\n" + "550 350 B\n" + "975 0 B\n" + "550 375 B\n" + "350 225 B\n" + "150 100 B\n" + "350 450 B\n" + "350 475 B\n" + "775 125 B\n" + "775 150 B\n" + "150 625 B\n" + "575 275 B\n" + "150 650 B\n" + "575 300 B\n" +
                    "975 700 B\n" + "575 325 B\n" + "775 525 B\n" + "975 725 B\n" + "575 350 B\n" + "775 550 B\n" + "575 375 B\n" + "375 225 B\n" + "375 250 B\n" + "175 100 B\n" + "175 125 B\n" + "375 425 B\n" + "375 450 B\n" + "800 125 B\n" + "175 600 B\n" + "600 250 B\n" + "175 625 B\n" + "600 275 B\n" + "800 550 B\n" + "600 375 B\n" + "800 575 B\n" + "800 600 B\n" + "400 250 B\n" + "400 275 B\n" + "200 125 B\n" + "200 150 B\n" + "0 0 B\n" + "400 400 B\n" + "400 425 B\n" + "825 100 B\n" + "825 125 B\n" + "400 575 0\n" + "200 575 B\n" + "200 600 B\n" + "625 250 B\n" + "625 375 B\n" + "625 400 B\n" + "825 600 B\n" + "825 625 B\n" + "425 275 B\n" + "225 150 B\n" + "0 725 B\n" + "425 375 B\n" + "625 575 0\n" + "25 0 B\n" + "425 400 B\n" + "25 25 B\n" + "850 75 B\n" + "850 100 B\n" + "850 300 0\n" + "225 550 B\n" + "225 575 B\n" + "650 225 B\n" + "650 250 B\n" + "650 400 B\n" + "850 625 B\n" + "450 275 B\n" + "450 300 B\n" + "250 150 B\n" + "25 725 B\n" + "250 175 B\n" + "450 375 B");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        try {
            bw = new BufferedWriter(new FileWriter("defaultMap03.txt"));
            bw.write("0\n" + "450 425 B\n" + "650 675 B\n" + "450 525 Boss\n" + "250 350 B\n" + "875 250 B\n" + "250 425 B\n" + "250 450 B\n" + "250 475 B\n" + "450 675 B\n" + "250 500 B\n" + "875 350 B\n" + "250 525 B\n" + "250 550 B\n" + "50 375 B\n" + "250 575 B\n" + "250 600 B\n" + "250 625 B\n" + "250 650 B\n" + "475 100 B\n" + "250 675 B\n" + "475 125 B\n" + "675 350 B\n" + "675 425 B\n" + "275 150 B\n" + "475 350 B\n" + "275 175 B\n" + "475 425 B\n" + "675 675 B\n" + "275 350 B\n" + "700 50 B\n" + "900 250 B\n" + "275 425 B\n" + "700 75 B\n" + "700 100 B\n" + "475 675 B\n" + "900 350 B\n" + "75 350 B\n" + "900 375 B\n" + "75 375 B\n" + "500 25 H\n" + "500 100 B\n" + "275 675 B\n" + "500 125 B\n" + "700 350 B\n" + "75 525 0\n" + "700 425 B\n" + "700 450 B\n" + "700 475 B\n" + "300 100 B\n" + "700 500 B\n" + "300 125 B\n" + "700 525 B\n" + "300 150 B\n" + "500 350 B\n" + "700 550 B\n" + "700 575 B\n" + "700 600 B\n" + "500 425 B\n" + "700 625 B\n" + "700 650 B\n" + "700 675 B\n" +"300 350 B\n" + "300 425 B\n" + "725 100 B\n" + "500 675 B\n" + "725 125 B\n" + "725 150 B\n" + "100 350 B\n" + "925 375 B\n" + "525 100 B\n" + "300 675 B\n" + "525 125 B\n" + "725 350 B\n" + "325 50 B\n" + "325 75 B\n" + "325 100 B\n" + "525 350 B\n" + "525 425 B\n" + "325 350 B\n" + "325 425 B\n" + "125 250 B\n" + "525 675 B\n" + "750 150 B\n" + "750 175 B\n" + "125 350 B\n" + "950 375 B\n" + "550 100 B\n" + "325 675 B\n" + "550 125 B\n" + "750 350 B\n" + "550 350 B\n" + "550 425 B\n" + "350 350 B\n" + "150 225 B\n" + "350 425 B\n" + "150 250 B\n" + "550 675 B\n" + "775 175 B\n" + "150 350 B\n" +
                    "975 375 B\n" + "775 200 B\n" + "350 675 B\n" + "575 125 B\n" + "775 350 B\n" + "575 350 B\n" + "575 425 B\n" + "375 350 B\n" + "175 225 B\n" + "375 425 B\n" + "575 675 B\n" + "175 350 B\n" + "800 200 B\n" + "600 25 B\n" + "800 225 B\n" + "600 50 B\n" + "600 75 B\n" + "600 100 B\n" + "375 675 B\n" +
                    "600 125 B\n" + "800 350 B\n" + "600 350 B\n" + "600 425 B\n" + "400 350 B\n" + "200 200 B\n" + "200 225 B\n" + "400 425 B\n" + "600 675 B\n" + "200 350 B\n" + "825 225 B\n" + "400 675 B\n" +
                    "825 350 B\n" + "0 375 B\n" + "425 25 B\n" + "425 50 B\n" + "425 75 B\n" + "425 100 B\n" + "425 125 B\n" + "625 350 B\n" + "625 425 B\n" + "425 350 B\n" + "225 200 B\n" + "425 425 B\n" + "625 675 B\n" + "225 350 B\n" + "850 225 B\n" +
                    "850 250 B\n" + "425 675 B\n" + "850 350 B\n" + "25 375 B\n" + "450 125 B\n" + "650 350 B\n" + "850 550 0\n" + "650 425 B\n" + "450 350 B\n" + "250 175 B\n" + "250 200 B\n");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        try {
            bw = new BufferedWriter(new FileWriter("defaultMap04.txt"));
            bw.write("0\n" + "875 100 B\n" + "875 125 B\n" + "650 725 B\n" + "675 25 B\n" + "675 100 B\n" + "675 125 B\n" + "450 725 B\n" + "475 25 B\n" + "675 225 B\n" + "250 675 B\n" + "475 125 B\n" +
                    "250 700 B\n" + "875 600 B\n" + "475 225 B\n" + "875 625 B\n" + "275 50 B\n" + "275 75 B\n" + "900 125 B\n" + "675 700 B\n" + "900 150 B\n" + "675 725 B\n" + "700 25 B\n" + "475 725 B\n" + "500 25 B\n" + "700 225 B\n" +"500 125 B\n" + "275 700 B\n" + "900 550 B\n" +
                    "900 575 B\n" + "900 600 B\n" + "500 225 B\n" + "300 50 B\n" + "700 700 B\n" + "925 150 B\n" + "925 175 B\n" + "925 200 B\n" + "725 25 B\n" + "925 225 B\n" + "925 250 B\n" + "925 275 B\n" + "925 300 B\n" + "925 325 B\n" + "925 350 B\n" +
                    "500 725 B\n" + "925 375 B\n" + "925 400 B\n" + "525 25 B\n" + "725 225 B\n" + "925 425 B\n" + "925 450 B\n" + "925 475 B\n" + "925 500 B\n" + "525 125 B\n" + "925 525 B\n" + "300 700 B\n" + "925 550 B\n" + "300 725 B\n" + "525 225 B\n" + "325 50 B\n" + "725 675 B\n" + "725 700 B\n" + "750 25 B\n" + "750 50 B\n" + "525 725 B\n" + "550 25 B\n" + "750 225 B\n" + "750 250 B\n" + "750 275 B\n" + "750 300 B\n" + "550 125 B\n" + "750 325 B\n" + "550 150 B\n" + "750 350 B\n" + "325 725 B\n" + "550 175 B\n" + "750 375 B\n" + "550 200 B\n" + "750 400 B\n" + "350 25 B\n" + "550 225 B\n" + "750 425 B\n" + "550 250 B\n" + "550 275 B\n" + "550 300 B\n" + "550 325 B\n" + "550 350 B\n" + "550 375 B\n" + "550 400 B\n" + "350 225 B\n" + "550 425 B\n" + "350 250 B\n" + "550 450 B\n" + "350 275 B\n" + "550 475 B\n" + "750 675 B\n" + "350 300 B\n" + "550 500 B\n" + "350 325 B\n" + "550 525 B\n" + "350 350 B\n" + "550 550 B\n" + "350 375 B\n" + "550 575 B\n" + "350 400 B\n" + "775 50 B\n" + "350 425 B\n" +
                    "550 725 B\n" + "575 25 B\n" + "575 125 B\n" + "350 725 B\n" + "375 25 B\n" + "575 225 B\n" + "375 225 B\n" + "775 675 B\n" + "175 150 B\n" + "175 175 B\n" + "175 200 B\n" + "800 50 B\n" + "175 225 B\n" + "800 75 B\n" + "175 250 B\n" + "175 275 B\n" + "175 300 B\n" + "175 325 B\n" + "575 725 B\n" + "175 350 B\n" + "175 375 B\n" + "600 25 B\n" + "175 400 B\n" + "175 425 B\n" + "175 450 B\n" + "600 100 B\n" + "175 475 B\n" + "600 125 B\n" + "175 500 B\n" + "175 525 B\n" + "375 725 B\n" + "175 550 B\n" + "175 575 B\n" + "400 25 B\n" + "600 225 B\n" + "175 600 B\n" + "175 625 B\n" + "175 650 B\n" + "400 225 B\n" + "800 650 B\n" + "800 675 B\n" + "200 125 B\n" + "200 150 B\n" + "825 75 B\n" + "600 725 B\n" + "625 25 B\n" + "625 100 B\n" + "625 125 B\n" + "400 725 B\n" + "425 25 B\n" + "625 225 B\n" + "200 650 B\n" + "200 675 B\n" + "425 125 B\n" + "625 375 H\n" + "425 225 B\n" + "825 625 B\n" + "825 650 B\n" + "225 100 B\n" + "225 125 B\n" + "850 75 B\n" + "850 100 B\n" + "625 725 B\n" + "650 25 B\n" + "650 100 B\n" + "650 125 B\n" + "425 725 B\n" + "450 25 B\n" + "650 225 B\n" + "225 675 B\n" + "450 125 B\n" + "25 575 0\n" + "450 225 B\n" + "850 625 B\n" + "250 75 B\n" +
                    "250 100 B\n"
            );
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }



    }
}
