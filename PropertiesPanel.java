package MyGame19;

import javax.swing.*;
import java.awt.*;

public class PropertiesPanel extends JPanel
{
    boolean isCustom = false; // 是否是自定义难度
    ButtonGroup levelGroup = new ButtonGroup();
    JRadioButton easyButton = new JRadioButton("简单");
    JRadioButton mediumButton = new JRadioButton("中等");
    JRadioButton hardButton = new JRadioButton("困难");
    JRadioButton lunaticButton = new JRadioButton("Lunatic");
    JRadioButton customButton = new JRadioButton("自定义");
    JButton backButton = null;


    public PropertiesPanel(Game game)
    {
        Game.cardPanel.add(this, "properties");
        this.setBackground(new Color(30, 30, 50));
        this.setLayout(null);
        drawUI(game);
    }

    @Override
    public void paint(Graphics g)
    {
        super.paint(g);

    }

    public void drawUI(Game game)
    {
        Font font=new Font("微软雅黑", Font.BOLD, 16);
        easyButton.setFont(font);
        easyButton.setBackground(Color.WHITE);
        easyButton.setForeground(Color.BLACK);
        easyButton.setFocusPainted(false);
        easyButton.setBounds(10, 10, 70, 30); // 设置位置和大小
        easyButton.addActionListener(e->
        {
            if(!customButton.isSelected()) {
                setHeroVelocity(200);
                setEnemyVelocity(100);
                setEnemyTankCount(1);
                setPerceptionLength(0);
                setTargetLength(0);
            }
//            System.out.println(customButton.isSelected());
        });

        mediumButton.setFont(font);
        mediumButton.setBackground(Color.green);
        mediumButton.setForeground(Color.BLACK);
        mediumButton.setFocusPainted(false);
        mediumButton.setBounds(90, 10, 70, 30); // 设置位置和大小
        mediumButton.addActionListener(e->
        {
            if(!customButton.isSelected()) {
                setHeroVelocity(250);
                setEnemyVelocity(200);
                setEnemyTankCount(3);
                setPerceptionLength(150);
                setTargetLength(100);
            }
//            System.out.println(customButton.isSelected());
        });

        hardButton.setFont(font);
        hardButton.setBackground(Color.yellow);
        hardButton.setForeground(Color.BLACK);
        hardButton.setFocusPainted(false);
        hardButton.setBounds(170, 10, 70, 30); // 设置位置和大小
        hardButton.addActionListener(e->{
            if(!customButton.isSelected()) {
                setHeroVelocity(250);
                setEnemyVelocity(270);
                setEnemyTankCount(4);
                setDifficultMode(true);
                setExistBoss(true);
                setPerceptionLength(350);
                setTargetLength(200);
            }
//            System.out.println(customButton.isSelected());
        });

        lunaticButton.setFont(font);
        lunaticButton.setBackground(Color.red);
        lunaticButton.setForeground(Color.BLACK);
        lunaticButton.setFocusPainted(false);
        lunaticButton.setBounds(250, 10, 130, 30); // 设置位置和大小
        lunaticButton.addActionListener(e->
        {
            if(!customButton.isSelected()){
                setHeroVelocity(300);
                setEnemyVelocity(400);
                setEnemyTankCount(6);
                setDifficultMode(true);
                setExistBoss(true);
                setPerceptionLength(800);
                setTargetLength(600);
            }
//            System.out.println(customButton.isSelected());
        });
        //自定义面板
        customButton.setFont(font);
        customButton.setBackground(Color.blue);
        customButton.setForeground(Color.BLACK);
        customButton.setFocusPainted(false);
        customButton.setBounds(10, 50, 130, 30); // 设置位置和大小
        customButton.addActionListener(e->
        {
//            System.out.println(customButton.isSelected());
        });

        levelGroup.add(easyButton);
        levelGroup.add(mediumButton);
        levelGroup.add(hardButton);
        levelGroup.add(lunaticButton);
        levelGroup.add(customButton);

        JPanel levelPanel=new JPanel();
        levelPanel.setLayout(null);
        levelPanel.add(easyButton);
        levelPanel.add(mediumButton);
        levelPanel.add(hardButton);
        levelPanel.add(lunaticButton);
        levelPanel.add(customButton);
        levelPanel.setBackground(new Color(30, 30, 50));
        levelPanel.setBounds(30,30,400,100);
        this.add(levelPanel);

        backButton = new JButton("返回主菜单");
        backButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        backButton.setBackground(new Color(200, 100, 100));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBounds(1020, 300, 150, 40); // 设置位置和大小
        backButton.addActionListener(e->
        {
            game.backToStartPanelFromOthers();
        });
        this.add(backButton);

        // 设置默认选中按钮

        //处理对敌方坦克速度的输入
        JLabel signEnemyLabel = new JLabel("请输入敌方坦克速度：");
        signEnemyLabel.setForeground(Color.PINK);
        signEnemyLabel.setFont(font);
        JTextField enemyVelocityField = new JTextField(4);
        JLabel warnEnemyLabel= new JLabel("建议在150到500之间，太低会导致无法运动");
        warnEnemyLabel.setFont(font);
        warnEnemyLabel.setForeground(Color.PINK);
        JPanel enemyVelocityPanel = new JPanel();
        enemyVelocityPanel.add(signEnemyLabel);
        enemyVelocityPanel.add(enemyVelocityField);
        enemyVelocityPanel.add(warnEnemyLabel);
        enemyVelocityPanel.setBackground(new Color(30, 30, 50));
        enemyVelocityPanel.setBounds(30,150,700, 50);
        this.add(enemyVelocityPanel);


        //处理对英雄坦克速度的输入
        JLabel signHeroLabel = new JLabel("请输入我方坦克速度：");
        signHeroLabel.setForeground(Color.PINK);
        signHeroLabel.setFont(font);
        JTextField heroVelocityField = new JTextField(4);
        JLabel warnHeroLabel= new JLabel("建议在150到500之间，太低会导致无法运动");
        warnHeroLabel.setFont(font);
        warnHeroLabel.setForeground(Color.PINK);
        JPanel heroVelocityPanel = new JPanel();
        heroVelocityPanel.add(signHeroLabel);
        heroVelocityPanel.add(heroVelocityField);
        heroVelocityPanel.add(warnHeroLabel);
        heroVelocityPanel.setBackground(new Color(30, 30, 50));
        heroVelocityPanel.setBounds(30,200,700, 50);
        this.add(heroVelocityPanel);

        //处理对敌方坦克数量的输入
        JLabel signEnemyCountLabel = new JLabel("请输入敌方坦克数量：");
        signEnemyCountLabel.setForeground(Color.PINK);
        signEnemyCountLabel.setFont(font);
        JTextField enemyCountField = new JTextField(2);
        JLabel warnEnemyCountLabel= new JLabel("建议在1到7之间");
        warnEnemyCountLabel.setFont(font);
        warnEnemyCountLabel.setForeground(Color.PINK);
        JPanel enemyCountPanel = new JPanel();
        enemyCountPanel.add(signEnemyCountLabel);
        enemyCountPanel.add(enemyCountField);
        enemyCountPanel.add(warnEnemyCountLabel);
        enemyCountPanel.setBackground(new Color(30, 30, 50));
        enemyCountPanel.setBounds(30,250,700, 50);
        this.add(enemyCountPanel);

        //处理对AI难度的输入
        JLabel signSuperAILabel = new JLabel("请输入是否开启困难AI：");
        signSuperAILabel.setForeground(Color.PINK);
        signSuperAILabel.setFont(font);
        JTextField superAIField = new JTextField(1);
        JLabel warnSuperAILabel = new JLabel("1开启，0关闭");
        warnSuperAILabel.setFont(font);
        warnSuperAILabel.setForeground(Color.PINK);
        JPanel superAIPanel = new JPanel();
        superAIPanel.add(signSuperAILabel);
        superAIPanel.add(superAIField);
        superAIPanel.add(warnSuperAILabel);
        superAIPanel.setBackground(new Color(30, 30, 50));
        superAIPanel.setBounds(30,300,700, 50);
        this.add(superAIPanel);

        //处理对规避检测范围的输入
        JLabel perceptionLengthLabel = new JLabel("请输入规避检测范围：");
        perceptionLengthLabel.setForeground(Color.PINK);
        perceptionLengthLabel.setFont(font);
        JTextField perceptionLengthField = new JTextField(4);
        JLabel warnperceptionLengthLabel = new JLabel("与屏幕比大约1：1");
        warnperceptionLengthLabel.setFont(font);
        warnperceptionLengthLabel.setForeground(Color.PINK);
        JPanel perceptionLengthPanel = new JPanel();
        perceptionLengthPanel.add(perceptionLengthLabel);
        perceptionLengthPanel.add(perceptionLengthField);
        perceptionLengthPanel.add(warnperceptionLengthLabel);
        perceptionLengthPanel.setBackground(new Color(30, 30, 50));
        perceptionLengthPanel.setBounds(30,350,700, 50);
        this.add(perceptionLengthPanel);

        //处理对追踪射击范围的输入
        JLabel targetShotLengthLabel = new JLabel("请输入追踪射击的范围：");
        targetShotLengthLabel.setForeground(Color.PINK);
        targetShotLengthLabel.setFont(font);
        JTextField targetShotLengthField = new JTextField(4);
        JLabel warntargetShotLengthLabel = new JLabel("与屏幕比大约1：1");
        warntargetShotLengthLabel.setFont(font);
        warntargetShotLengthLabel.setForeground(Color.PINK);
        JPanel targetShotLengthPanel = new JPanel();
        targetShotLengthPanel.add(targetShotLengthLabel);
        targetShotLengthPanel.add(targetShotLengthField);
        targetShotLengthPanel.add(warntargetShotLengthLabel);
        targetShotLengthPanel.setBackground(new Color(30, 30, 50));
        targetShotLengthPanel.setBounds(30,400,700, 50);
        this.add(targetShotLengthPanel);

        JLabel existBossLabel = new JLabel("请输入是否有boss：");
        existBossLabel.setForeground(Color.PINK);
        existBossLabel.setFont(font);
        JTextField existBossField = new JTextField(1);
        JLabel warnexistBossLabel = new JLabel("1为是，0为否");
        warnexistBossLabel.setFont(font);
        warnexistBossLabel.setForeground(Color.PINK);
        JPanel existBossPanel = new JPanel();
        existBossPanel.add(existBossLabel);
        existBossPanel.add(existBossField);
        existBossPanel.add(warnexistBossLabel);
        existBossPanel.setBackground(new Color(30, 30, 50));
        existBossPanel.setBounds(30,450,700, 50);
        this.add(existBossPanel);

        // 添加保存设置按钮
        JButton saveButton = new JButton("保存设置");
        saveButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        saveButton.setBackground(new Color(200, 100, 100));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setBounds(1020, 250, 150, 40); // 设置位置和大小
        saveButton.addActionListener(e->
        {
            if(customButton.isSelected())
            {
                try {
                    int heroVelocity = Integer.parseInt(heroVelocityField.getText());
                    int enemyVelocity = Integer.parseInt(enemyVelocityField.getText());
                    int enemyCount = Integer.parseInt(enemyCountField.getText());
                    int perceptionLength = Integer.parseInt(perceptionLengthField.getText());
                    int targetShotLength = Integer.parseInt(targetShotLengthField.getText());
                    if(Integer.parseInt(existBossField.getText())==1)
                        MyPanel.existBoss = true;
                    else
                        MyPanel.existBoss = false;
                    if(Integer.parseInt(targetShotLengthField.getText())==1)
                        MyPanel.difficultMode = true;
                    else
                        MyPanel.difficultMode = false;
                    setHeroVelocity(heroVelocity);
                    setEnemyVelocity(enemyVelocity);
                    setEnemyTankCount(enemyCount);
                    setPerceptionLength(perceptionLength);
                    setTargetLength(targetShotLength);
                } catch (NumberFormatException ex) {
                    ex.printStackTrace();
                }
            }
        });
        this.add(saveButton);

    }

    public void setHeroVelocity(int velocity)
    {
        MyPanel.heroVelocity= velocity;
    }
    public void setEnemyVelocity(int velocity)
    {
        MyPanel.enemyVelocity= velocity;
    }
    public void setPerceptionLength(int length)
    {
        MyPanel.perceptionLength = length;
    }
    public void setTargetLength(int length)
    {
        MyPanel.targetShotLength = length;
    }
    public void setEnemyTankCount(int count)
    {
        MyPanel.enemyTankSize = count;
    }
    public void setDifficultMode(boolean isDifficult){
        MyPanel.difficultMode = isDifficult;
    }
    public void setExistBoss(boolean isExist) {
        MyPanel.existBoss = isExist;
    }
}
