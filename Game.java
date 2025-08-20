package MyGame19;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Game extends JFrame {
    MyPanel mp = null;
    static String formerFile="record.txt"; // 上一盘游戏的记录文件
    static boolean firstGame = true; // 是否是第一次开始游戏
    static JPanel startPanel = new JPanel(new GridBagLayout()); // 启动界面面板
    JButton button1 = new JButton("开始游戏");
    JButton button2 = new JButton("继续游戏");
    JButton button3= new JButton("设置地图");
    JButton button4=new JButton("自定义游戏");
    JButton button5=new JButton("属性设置");
    JButton button6=new JButton("闯关模式");
    Dimension buttonSize = new Dimension(200, 60);
    static CardLayout cardLayout = new CardLayout(); // 卡片布局管理器
    static JPanel cardPanel = new JPanel(cardLayout); // 主面板
    static GridBagConstraints gbc = new GridBagConstraints();
    public static void main(String[] args) {
        new Game();
    }

    public Game() {//初始化不同面板
        // 设置窗口属性
        this.setTitle("坦克大战");
        this.setSize(1400, 800);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null); // 居中显示
        // 配置启动界面
        configureStartPanel();
//        configureGamePanel();
        // 添加卡片面板
        cardPanel.add(startPanel, "start");
        this.add(cardPanel);

        // 添加窗口关闭监听器
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                if (mp != null) {
                    Recorder.keepRecord(mp.hero,mp.boss,mp.enemytanks,mp.walls,formerFile);
                }
            }
        });
        // 显示窗口
        this.setVisible(true);
    }
    public MyPanel getMyPanel() {
        return this.mp;
    }
    private void configureStartPanel() {//具体设计StartPanel面板
        // 设置启动界面背景
        startPanel.setBackground(new Color(30, 30, 50));
        startPanel.setLayout(new GridBagLayout());//网格布局
        // 创建标题
        JLabel titleLabel = new JLabel("坦克大战", SwingConstants.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 48));
        titleLabel.setForeground(Color.YELLOW);

        // 配置按钮样式
        Font font=new Font("微软雅黑", Font.BOLD, 24);
        button1.setFont(font);
        button1.setBackground(new Color(70, 130, 180));
        button1.setForeground(Color.WHITE);
        button1.setFocusPainted(false);
        button1.setSize(buttonSize);

        button2.setFont(font);
        button2.setBackground(new Color(50, 150, 100));
        button2.setForeground(Color.WHITE);
        button2.setFocusPainted(false);
        button2.setSize(buttonSize);

        button3.setFont(font);
        button3.setBackground(Color.BLUE);
        button3.setForeground(Color.WHITE);
        button3.setFocusPainted(false);
        button3.setSize(buttonSize);

        button4.setFont(font);
        button4.setBackground(Color.green);
        button4.setForeground(Color.WHITE);
        button4.setFocusPainted(false);
        button4.setSize(buttonSize);

        button5.setFont(font);
        button5.setBackground(Color.PINK);
        button5.setForeground(Color.WHITE);
        button5.setFocusPainted(false);
        button5.setSize(buttonSize);

        button6.setFont(font);
        button6.setBackground(Color.LIGHT_GRAY);
        button6.setForeground(Color.WHITE);
        button6.setFocusPainted(false);
        button6.setSize(buttonSize);

        // 添加按钮监听器
        button1.addActionListener(e -> startGame("1"));
        button2.addActionListener(e -> startGame("2"));
        button3.addActionListener(e->startEditor());
        button4.addActionListener(e -> startGame("3"));
        button5.addActionListener(e->startProperties());
        button6.addActionListener(e->startDefaultMap());
        // 创建按钮面板
        JPanel buttonPanel = new JPanel(new GridLayout(6, 1, 0, 20));
        buttonPanel.setOpaque(false); // 透明背景
        buttonPanel.add(button1);
        buttonPanel.add(button2);
        buttonPanel.add(button3);
        buttonPanel.add(button4);
        buttonPanel.add(button6);
        buttonPanel.add(button5);
        // 使用GridBagConstraints调控布局

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 50, 0); // 底部间距
        startPanel.add(titleLabel, gbc);
        gbc.gridy = 1;
        startPanel.add(buttonPanel, gbc);//设计开始界面

    }
    public void startDefaultMap()
    {
        System.out.println("yes");
        DefaultMapPanel defaultMapPanel=new DefaultMapPanel(this);
        cardLayout.show(cardPanel,"defaultMap");
        this.setTitle("关卡选择");
    }
    private void startProperties() {
        PropertiesPanel propertiesPanel = new PropertiesPanel(this);
        cardLayout.show(cardPanel, "properties");
        this.setTitle("属性设置");
    }
    private void startEditor()
    {
        MapEditor editor = new MapEditor(this);
        cardLayout.show(cardPanel,"editor");
        this.setTitle("地图编辑器");

    }
    public void backToStartPanelFromOthers() {
        // 切换到启动面板
        cardLayout.show(cardPanel, "start");
        this.setTitle("坦克大战");
    }
    public void backToStartPanelFromGame() {
        // 切换到启动面板
        cardLayout.show(cardPanel, "start");
        if(mp!=null) {
            mp.setRunning(false);
//            Recorder.clearRecordFile();
            Recorder.keepRecord(mp.hero,mp.boss,mp.enemytanks,mp.walls,formerFile);
            Recorder.times++;
        }
    }
    public void startGame(String key) {
        if(firstGame)
        {
            if("1".equals(key)){
                mp = new MyPanel(key, this);//初始化游戏面板
                cardPanel.add(mp, "game");
                firstGame = false;
            }else
            {
                return;
            }
        }else {
            mp.setKey(key);
            mp.resetGame();
        }
        cardLayout.show(cardPanel, "game");
        // 启动游戏线程
        Thread gameThread = new Thread(mp);
        gameThread.start();
        // 设置键盘监听
        mp.requestFocusInWindow(); // 确保游戏面板获得焦点
    }
}
