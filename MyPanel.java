package MyGame19;


import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.*;
import java.util.List;
import java.util.Timer;


public class MyPanel extends JPanel implements Runnable {//提供主要的显示功能
    static int heroVelocity=200;
    static int enemyVelocity=200;
    static int enemyTankSize=3;//敌人坦克数量
    static boolean difficultMode = false;//是否是困难模式
    static int perceptionLength=400;        //800几乎全屏，大约和游戏界面大小1：1
    static int targetShotLength=300;//追踪敌人的范围
    static boolean existBoss=false;

    Hero hero=null;
    Boss boss=null;
    boolean flag=false;
    String key=null;//记录游戏类型
    boolean running=true;//游戏是否运行
    List<EnemyTank> enemytanks=new ArrayList<>();//敌人坦克集合
    List<Node> nodes = new ArrayList<>(); // 用于存储节点数据
    List<Wall> walls=new ArrayList<>();//墙壁集合
    Vector <Bomb> bombs=new Vector<>();//炸弹集合
    List<functionBox> functionBoxes=new ArrayList<>();//功能盒子集合

    Timer startTimer=new Timer();

    JButton backButton =null;
    private LinkedList<Integer> pressedDirections = new LinkedList<>();//储存方向数据，以最后一个方向为准

    Image picture1=null;
    Image picture2=null;
    Image picture3=null;
    Image picture4=null;
    public void setRunning(boolean running) {
        this.running = running;
    }
    public boolean isRunning() {
        return running;
    }
    public void showInfo(Graphics g)
    {
        g.setColor(Color.BLACK);
        Font font =new Font("宋体",Font.BOLD,25);
        g.setFont(font);
        g.drawString("累计击败坦克数量",1020,30);
        drawTank(1020,60,g,0,1);
        g.setColor(Color.BLACK);
        g.drawString(Recorder.getDeadEnemyTankNum()+"",1080,100);
        g.drawString("当前英雄坦克速度："+hero.getVelocity(),1020,150);
    }


    public void setKey(String key){this.key=key;}

    public void resetGame()
    {
        this.running = true;
        this.bombs.clear();
        this.walls.clear();
        this.enemytanks.clear(); // 确保先清空现有坦克

        switch (key){
            case "1"://除第一次的开始游戏
                this.hero.reset();
                hero.setVelocity(heroVelocity);
                Recorder.setDeadEnemyTankNum(0);
                startFunctionBoxes();
                for(int i=0;i<5;i++)
                {
                    Wall wall=new Wall(150+i*  Wall.width,100,"B");
                    walls.add(wall);
                }
                for (int i = 0; i < enemyTankSize; i++) {
                    EnemyTank enemyTank = new EnemyTank(200 + i * 100, 200, 2);
                    enemyTank.setEnemyTanks(enemytanks);
                    enemyTank.setWalls(walls);
                    enemyTank.setHero(hero);
                    enemyTank.setBoss(boss);
                    enemyTank.setPerceptionLength(perceptionLength);
                    enemyTank.setTargetShotLength(targetShotLength);
                    enemyTank.setDifficultMode(difficultMode);
                    enemyTank.setVelocity(enemyVelocity);
                    new Thread(enemyTank).start();
                    enemytanks.add(enemyTank);
                }
                if(existBoss){
                    boss = new Boss(500, 300, 0);
                    boss.setEnemyTanks(enemytanks);
                    boss.setWalls(walls);
                    boss.setHero(hero);
                    boss.setVelocity(300);
                    new Thread(boss).start();
                }

                Game.formerFile="record.txt";
//                Recorder.setEnemyTanks(enemytanks);
                break;
            case "2"://继续游戏
                Recorder.setDeadEnemyTankNum( Recorder.getDeadEnemyTankNum());
                nodes =  Recorder.getNodes( Game.formerFile);
                startFunctionBoxes();
                for ( Node node : nodes) {
                    if(node.getState()==null) {//说明读取到的是坦克
                        EnemyTank enemyTank = new EnemyTank(node.getX(), node.getY(), node.getDirection());
                        enemyTank.setEnemyTanks(enemytanks);
                        enemyTank.setWalls(walls);
                        enemyTank.setBoss(boss);
                        enemyTank.setDifficultMode(difficultMode);
                        enemyTank.setPerceptionLength(perceptionLength);
                        enemyTank.setTargetShotLength(targetShotLength);
                        enemyTank.setHero(hero);
                        enemyTank.setVelocity(enemyVelocity);
                        new Thread(enemyTank).start();
                        enemytanks.add(enemyTank);
                    }else if("B".equals(node.getState()))
                    {
                         Wall wall=new Wall(node.getX(), node.getY(),node.getState());
                        walls.add(wall);
                    }else if("H".equals(node.getState()))
                    {
                        this.hero.reset(node.getX(), node.getY());
                        hero.setVelocity(heroVelocity);
                    }else if("Boss".equals(node.getState()))
                    {
                        boss= new Boss(node.getX(), node.getY(), 0);
                        boss.setEnemyTanks(enemytanks);
                        boss.setWalls(walls);
                        boss.setHero(hero);
                        boss.setVelocity(300);
                        boss.isLive = true;
                        boss.shots.clear();
                        new Thread(boss).start();

                    }
                }
                nodes.clear(); // 清空nodes列表避免重复添加
//                Recorder.setEnemyTanks(enemytanks);
                break;
            case "3"://自定义游戏
                Recorder.setDeadEnemyTankNum(0);
                nodes =  Recorder.getNodes("map.txt");
                startFunctionBoxes();
                //先加载墙，防止坦克生成后卡住
                for(Node node:nodes)
                {
                    if("B".equals(node.getState()))
                    {
                        Wall wall=new Wall(node.getX(), node.getY(),node.getState());
                        walls.add(wall);
                    }
                }
                for(Node node:nodes)
                {
                    if(node.getState() == null) {//说明读取到的是坦克
                        EnemyTank enemyTank = new EnemyTank(node.getX(), node.getY(), node.getDirection());
//                        System.out.println("读取到坦克，位置：" + node.getX() + ", " + node.getY() + ", 方向：" + node.getDirection());
                        enemyTank.setEnemyTanks(enemytanks);
                        enemyTank.setWalls(walls);
                        enemyTank.setHero(hero);
                        enemyTank.setBoss(boss);
                        enemyTank.setPerceptionLength(perceptionLength);
                        enemyTank.setTargetShotLength(targetShotLength);
                        enemyTank.setDifficultMode(difficultMode);
                        enemyTank.setVelocity(enemyVelocity);
                        new Thread(enemyTank).start();
                        enemytanks.add(enemyTank);
                    }else if("H".equals(node.getState())) {
                        this.hero.reset(node.getX(), node.getY());
                        hero.setVelocity(heroVelocity);
                    }else if("Boss".equals(node.getState()))
                    {
                        boss= new Boss(node.getX(), node.getY(), 0);
                        boss.setEnemyTanks(enemytanks);
                        boss.setWalls(walls);
                        boss.setHero(hero);
                        boss.setVelocity(300);
                        boss.isLive = true;
                        boss.shots.clear();
                        new Thread(boss).start();
                    }
                }
                 Game.formerFile = "map.txt";
                nodes.clear(); // 清空nodes列表避免重复添加
                break;
        }
        Recorder.setBoss(boss);
//        Recorder.setEnemyTanks(enemytanks);
    }
    public MyPanel(String key, Game game) {//初始化各种参数
        setDoubleBuffered(true);
        this.key= key;
        hero =new Hero(100,100,0);//初始化位置
        hero.setWalls(walls);
        // 设置键盘绑定
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // 绑定按键按下
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, false), "pressW");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0, false), "pressS");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0, false), "pressA");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0, false), "pressD");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_J, 0, false), "pressJ");
        // 绑定按键释放
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_W, 0, true), "releaseW");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, 0, true), "releaseS");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_A, 0, true), "releaseA");
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_D, 0, true), "releaseD");

        // 处理按键按下
        actionMap.put("pressW", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!pressedDirections.contains(0)) {
                    pressedDirections.add(0);
                }

            }
        });
        actionMap.put("pressS", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!pressedDirections.contains(2)) {
                    pressedDirections.add(2);
                }

            }
        });
        actionMap.put("pressA", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!pressedDirections.contains(3)) {
                    pressedDirections.add(3);
                }
            }
        });
        actionMap.put("pressD", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(!pressedDirections.contains(1)) {
                    pressedDirections.add(1);
                }

            }
        });
        actionMap.put("pressJ", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hero.shotEnemy();
            }
        });
        // 处理按键释放
        actionMap.put("releaseW", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pressedDirections.remove(Integer.valueOf(0));//删除值为0的内容
            }
        });
        actionMap.put("releaseS", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pressedDirections.remove(Integer.valueOf(2));
            }
        });
        actionMap.put("releaseA", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pressedDirections.remove(Integer.valueOf(3));
            }
        });
        actionMap.put("releaseD", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pressedDirections.remove(Integer.valueOf(1));
            }
        });

        // 创建返回按钮
        backButton = new JButton("返回主菜单");
        backButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        backButton.setBackground(new Color(200, 100, 100));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBounds(1020, 200, 150, 40); // 设置位置和大小

        // 添加按钮点击事件
        backButton.addActionListener(e -> {
            game.backToStartPanelFromGame(); // 返回开始界面
        });

        this.add(backButton); // 添加按钮到面板
        this.setLayout(null); // 使用绝对布局


        switch(key)//第一次点击任意开始游戏的按钮
        {
            case "1"://新开游戏
                //创建敌人坦克
                startFunctionBoxes();
                for(int i=0;i<5;i++)
                {
                    Wall wall=new Wall(150+i* Wall.width,100,"B");
                    walls.add(wall);
                }
                for(int i=0;i<enemyTankSize;i++)
                {
                    EnemyTank enemyTank = new EnemyTank(200 + i * 100, 200, 2);
                    enemyTank.setEnemyTanks(enemytanks);
                    enemyTank.setWalls(walls);
                    enemyTank.setDifficultMode(difficultMode);
                    enemyTank.setHero(hero);
                    enemyTank.setBoss(boss);
                    enemyTank.setPerceptionLength(perceptionLength);
                    enemyTank.setTargetShotLength(targetShotLength);
                    enemyTank.setVelocity(enemyVelocity);
                    new Thread(enemyTank).start();
//                    Shot shot=new Shot(enemyTank.getX()+15,enemyTank.getY()+60,enemyTank.getDirection());
//              shot.setSpeed(400);
//                    enemyTank.shots.add(shot);
//                    new Thread(shot).start();
                    enemytanks.add(enemyTank);
                }
                hero.setVelocity(heroVelocity);
                Recorder.setBoss(boss);
//                Recorder.setEnemyTanks(enemytanks);
                Game.formerFile="record.txt";
                break;
            case "2":
//                warningLabel=new JLabel("没有上次记录，请先开始游戏");
//                warningLabel.setFont(new Font("微软雅黑", Font.BOLD, 48));
//                warningLabel.setForeground(Color.YELLOW);
//                warningLabel.setVisible(true);
//                Game.startPanel.add(warningLabel,Game.gbc);//添加警告标签到开始面板
//                try
//                {
//                    Thread.sleep(2000); // 等待2秒后隐藏警告
//                    warningLabel.setVisible(false);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
                break;
            case "3":
//                warningLabel=new JLabel("请先开始游戏初始化按键监听");
//                warningLabel.setFont(new Font("微软雅黑", Font.BOLD, 48));
//                warningLabel.setForeground(Color.YELLOW);
//                warningLabel.setVisible(true);
//                Game.startPanel.add(warningLabel,Game.gbc);//添加警告标签到开始面板
//                try
//                {
//                    Thread.sleep(2000); // 等待2秒后隐藏警告
//                    warningLabel.setVisible(false);
//                } catch (InterruptedException e) {
//                    e.printStackTrace();
//                }
                break;
            default:
                System.out.println("你输入的有误,重新玩吧");
                System.exit(3);
                break;
        }

        //加载所需图片
        try {
            picture1 = ImageIO.read(MyPanel.class.getResourceAsStream("/bomb_1.png"));
            picture2 = ImageIO.read(MyPanel.class.getResourceAsStream("/bomb_2.png"));
            picture3 = ImageIO.read(MyPanel.class.getResourceAsStream("/bomb_3.png"));
            picture4 = ImageIO.read(MyPanel.class.getResourceAsStream("/SpeedUp.png"));
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "图片加载失败！");
        }
    }

    @Override//对初始化的内容进行绘制
    public void paint(Graphics g) {//初始化JPanel的时候会自动调用paint

        super.paint(g);
        g.fillRect(0,0,1000,750);
        showInfo(g);
        for(Iterator<EnemyTank> iterator = enemytanks.iterator(); iterator.hasNext();)
        {
            EnemyTank enemyTank=iterator.next();
            if(enemyTank.isLive){
                drawTank(enemyTank.getX(), enemyTank.getY(), g, enemyTank.getDirection(), 1);
                //画子弹
                for (Iterator<Shot> shot_iterator = enemyTank.shots.iterator(); shot_iterator.hasNext();) {
                    Shot shot = shot_iterator.next();
                    if (shot.isLive == true) {
                        g.setColor(Color.red);
                        g.draw3DRect(shot.x, shot.y, shot.width, shot.width, false);
                    }else
                    {
                        shot_iterator.remove(); // 移除已消失的子弹
                    }
                }
            }
        }
        if(boss!=null&&boss.isLive)
        {
            drawTank(boss.getX(), boss.getY(), g, boss.getDirection(), 2);
            for (Iterator<Shot> shot_iterator = boss.shots.iterator(); shot_iterator.hasNext();) {
                Shot shot = shot_iterator.next();
                if (shot.isLive) {
                    g.setColor(Color.red);
                    g.draw3DRect(shot.x, shot.y, shot.width, shot.width, false);
                }else
                {
                    shot_iterator.remove(); // 移除已消失的子弹
                }
            }
        }
        for(Iterator<Shot> iterator = hero.shots.iterator(); iterator.hasNext();)
        {
            Shot shot=iterator.next();
            if(shot.isLive)
            {
                g.setColor(Color.red);
                g.draw3DRect(shot.x,shot.y,shot.width,shot.width,false);
            }else
            {
                iterator.remove(); // 移除已消失的子弹
            }
        }

        for(Iterator<functionBox> functionBoxIterator=functionBoxes.iterator();functionBoxIterator.hasNext();)
        {
            functionBox box=functionBoxIterator.next();
            if(box!=null&& box.isLive)
            {
                g.drawImage(picture4, box.x, box.y, 50, 50, this);
            }
        }
        for(Iterator<Bomb> iterator = bombs.iterator(); iterator.hasNext();){
            Bomb bomb=iterator.next();
            if (bomb.lifetime > 14) {
                g.drawImage(picture1, bomb.x, bomb.y, 60, 60, this);
            } else if (bomb.lifetime > 7) {
                g.drawImage(picture2, bomb.x, bomb.y, 60, 60, this);
            } else if (bomb.lifetime > 0) {
                g.drawImage(picture3, bomb.x, bomb.y, 60, 60, this);
            }
            bomb.lifeDown();
            if (bomb.lifetime <= 0) {
                iterator.remove();
            }
        }

        if(hero.isLive){
            drawTank(hero.getX(), hero.getY(), g, hero.getDirection(), 0);
        }else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", 400, 375); // 在屏幕中央绘制
//            try
//            {
//                Thread.sleep(2000); // 等待2秒后退出
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
            return; // 不再绘制其他内容
        }

        for(Iterator<Wall> iterator = walls.iterator(); iterator.hasNext();)
        {
            Wall wall=iterator.next();
            if("B".equals(wall.getState())) {
                g.setColor(Color.GRAY);
                g.fill3DRect(wall.lx, wall.ly, wall.width, wall.height, false);
            }
        }

        backButton.repaint();//保证在顶层
    }
//    @Override
//    public void keyPressed(KeyEvent e) {
//
//    }
//    @Override
//    public void keyTyped(KeyEvent e) {
//    }
//    @Override
//    public void keyReleased(KeyEvent e) {
//
//    }



    public void drawTank(int x,int y,Graphics g,int direction,int type)
    {
        switch (type)
        {
            case 0://自己的坦克
                g.setColor(Color.cyan);
                break;
            case 1://敌人的坦克
                g.setColor(Color.yellow);
                break;
            case 2://Boss坦克
                g.setColor(new Color(128,0,128));
                break;
        }

        switch(direction)
        {
            case 0://向上
                g.fill3DRect(x,y,10,60,false);//左轮
                g.fill3DRect(x+30,y,10,60,false);//右轮
                g.fill3DRect(x+10,y+10,20,40,false);//车体
                g.fillOval(x+10,y+20,20,20);//炮台
                g.drawLine(x+20,y+30,x+20,y);//炮口
                break;
            case 1://向右
                g.fill3DRect(x,y,60,10,false);//左轮
                g.fill3DRect(x,y+30,60,10,false);//右轮
                g.fill3DRect(x+10,y+10,40,20,false);//车体
                g.fillOval(x+20,y+10,20,20);//炮台
                g.drawLine(x+30,y+20,x+60,y+20);//炮口
                break;
            case 2://向下
                g.fill3DRect(x,y,10,60,false);//左轮
                g.fill3DRect(x+30,y,10,60,false);//右轮
                g.fill3DRect(x+10,y+10,20,40,false);//车体
                g.fillOval(x+10,y+20,20,20);//炮台
                g.drawLine(x+20,y+30,x+20,y+60);//炮口
                break;
            case 3://向左
                g.fill3DRect(x,y,60,10,false);//左轮
                g.fill3DRect(x,y+30,60,10,false);//右轮
                g.fill3DRect(x+10,y+10,40,20,false);//车体
                g.fillOval(x+20,y+10,20,20);//炮台
                g.drawLine(x+30,y+20,x,y+20);//炮口
                break;
            default:
                System.out.println("没有方向");
                break;
        }
    }
    public void hitBoss()
    {
        for(Iterator<Shot> shotIterator = hero.shots.iterator(); shotIterator.hasNext();)
        {
            Shot shot=shotIterator.next();
            if(shot!=null&& shot.isLive)
            {
                if(isHit(shot,boss)) {
                    shot.isLive = false; // 子弹消失
                    boss.isLive = false; // Boss坦克消失

                    // 添加爆炸效果
                    Bomb bomb = new Bomb(boss.getX(), boss.getY());
                    bombs.add(bomb);
                    this.repaint();
                    Recorder.add();
                }
            }
        }
    }
    public void hitEnemyTank()
    {
        List<EnemyTank> tanksToRemove = new ArrayList<>();
        List<Shot> shotsToRemove = new ArrayList<>();
        if(boss!=null&&boss.isLive)
        {
            for(Iterator<Shot> shotIterator = hero.shots.iterator(); shotIterator.hasNext();)
            {
                Shot shot=shotIterator.next();
                if(isHit(shot,boss))
                {
                    shot.isLive = false; // 子弹消失
                    boss.isLive = false; // Boss坦克消失
                    shotsToRemove.add(shot);
                    // 添加爆炸效果
                    Bomb bomb = new Bomb(boss.getX(), boss.getY());
                    bombs.add(bomb);
                    this.repaint();
                    Recorder.add();
                }

            }
        }
        for(Iterator<Shot> iterator = hero.shots.iterator(); iterator.hasNext();){
            Shot shot = iterator.next();
            if (shot != null && shot.isLive) {
                for (Iterator<EnemyTank> enemy_iterator = enemytanks.iterator(); enemy_iterator.hasNext();) {
                    EnemyTank enemyTank = enemy_iterator.next();
                    // 判断子弹是否击中敌人坦克

                    boolean flag = isHit(shot, enemyTank);
                    if (flag) {
                        shot.isLive = false; // 子弹消失
                        enemyTank.isLive = false; // 敌人坦克消失

                        // 添加爆炸效果
                        Bomb bomb = new Bomb(enemyTank.getX(), enemyTank.getY());
                        bombs.add(bomb);
                        this.repaint();
                        tanksToRemove.add(enemyTank);
                        shotsToRemove.add(shot);
                        Recorder.add();
                    }
                }
            }
        }
        enemytanks.removeAll(tanksToRemove); // 移除所有被击中的敌人坦克
        hero.shots.removeAll(shotsToRemove); // 移除所有被击中的子弹
    }
    public boolean isHit(Shot shot, Tanker tank)
    {
        int [] shotBox = shot.getCollisionBox();
        int [] tankBox = tank.getCollisionBox();
        return (shotBox[0] < tankBox[2] &&
                shotBox[2] > tankBox[0] &&
                shotBox[1] < tankBox[3] &&
                shotBox[3] > tankBox[1]);
    }
    public void hitHero()//敌方坦克对我方的坦克攻击处理
    {
        if(boss!=null&&boss.isLive){
            List<Shot> shotsToRemove = new ArrayList<>();
            for (Iterator<Shot> bossShots = boss.shots.iterator(); bossShots.hasNext(); ) {
                Shot shot = bossShots.next();
                if (shot.isLive && hero.isLive) {
                    boolean flag = isHit(shot, hero);
                    if (flag) {
                        shot.isLive = false; // 子弹消失
                        shotsToRemove.add(shot);
                        hero.isLive = false; // 英雄坦克消失
                        // 添加爆炸效果
                        Bomb bomb = new Bomb(hero.getX(), hero.getY());
                        bombs.add(bomb);
                        this.repaint();
                    }
                }
            }
            boss.shots.removeAll(shotsToRemove); // 移除所有被击中的子弹
        }
        for(Iterator<EnemyTank> enemy_iterator = enemytanks.iterator(); enemy_iterator.hasNext();)
        {
            EnemyTank enemyTank=enemy_iterator.next();
            List<Shot> shotsToRemove = new ArrayList<>();
            for(Iterator<Shot> shot_iterator = enemyTank.shots.iterator(); shot_iterator.hasNext();)
            {
                Shot shot=shot_iterator.next();
                if (!shot.isLive ) {
                    continue;
                }
                boolean flag = isHit(shot,hero);
                if (flag) {
                    shot.isLive = false; // 子弹消失
                    hero.isLive = false; // 英雄坦克消失
                    shotsToRemove.add(shot);
                    // 添加爆炸效果
                    Bomb bomb = new Bomb(hero.getX(), hero.getY());
                    bombs.add(bomb);
                    this.repaint();

                }
            }
            enemyTank.shots.removeAll(shotsToRemove);
        }
    }

    private void handleMovement(double deltaTime)
    {
//        int newDirection = hero.getDirection();
        boolean isMoving = false;
        if(!pressedDirections.isEmpty()) {
            int direction = pressedDirections.getLast();
            hero.setDirection(direction);
            isMoving = true;
        }
        if (isMoving) {
            switch (hero.getDirection()) {
                case 0: hero.moveUp(); break;
                case 1: hero.moveRight(); break;
                case 2: hero.moveDown(); break;
                case 3: hero.moveLeft(); break;
            }
        }
    }
    public void hitWall()
    {
        List<Wall> wallsToRemove = new ArrayList<>();

        Map<int [], Shot> shotBoxes = new HashMap<>();
        if(boss!=null&&boss.isLive) {
            for (Iterator<Shot> bossShot = boss.shots.iterator(); bossShot.hasNext(); ) {
                Shot shot = bossShot.next();
                if (shot.isLive) {
                    int[] box = {shot.x, shot.y, shot.x + 5, shot.y + 5};
                    shotBoxes.put(box, shot);
                }
            }
        }
        for(Iterator<Shot> heroShot = hero.shots.iterator(); heroShot.hasNext();)
        {
            Shot shot = heroShot.next();
            if (shot.isLive) {
                int[] box = {shot.x, shot.y, shot.x + 5, shot.y + 5};
                shotBoxes.put(box,shot);
            }
        }

        for(Iterator<EnemyTank> enemyTankIterator = enemytanks.iterator(); enemyTankIterator.hasNext();)
        {
            EnemyTank enemyTank=enemyTankIterator.next();
            for(Iterator<Shot> enemyShot = enemyTank.shots.iterator(); enemyShot.hasNext();)
            {
                Shot shot = enemyShot.next();
                if (shot.isLive) {
                    int[] box = {shot.x, shot.y, shot.x + 5, shot.y + 5};
                    shotBoxes.put(box,shot);
                }
            }
        }

        synchronized (walls){
            for (Iterator<Wall> wallIterator = walls.iterator(); wallIterator.hasNext(); ) {
                Wall wall = wallIterator.next();
                int[] wallBox = wall.getCollisionBox();
                Set<int[]> keySet = shotBoxes.keySet();//取得所有的键
                for (Iterator<int[]> shotBox = keySet.iterator(); shotBox.hasNext(); ) {
                    int[] box = shotBox.next();
                    if (box[0] < wallBox[2] &&
                            box[2] > wallBox[0] &&
                            box[1] < wallBox[3] &&
                            box[3] > wallBox[1]) {
                        // 碰撞发生，处理子弹消失
                        Shot shot = shotBoxes.get(box);
                        shot.isLive = false;

                        wallsToRemove.add(wall);
                    }
                }
            }
            walls.removeAll(wallsToRemove);
        }
    }
    public void touchFunctionBoxes()
    {
        for(Iterator<functionBox> boxIterator=functionBoxes.iterator();boxIterator.hasNext();)
        {
            functionBox box=boxIterator.next();
            if(box!=null){
                int[] boxCollisionBox = box.getCollisionBox();
                int[] heroBox = hero.getCollisionBox();
                if (boxCollisionBox[0] < heroBox[2] &&
                        boxCollisionBox[2] > heroBox[0] &&
                        boxCollisionBox[1] < heroBox[3] &&
                        boxCollisionBox[3] > heroBox[1]) {
                    box.isLive = false;
                    hero.speedUp();
                }
            }
        }
    }
    public functionBox getUsablePlace()
    {
        int i=0;
        while(i<20)
        {
            i++;
            int row=(int) (Math.random()*28)+1;
            int col=(int) (Math.random()*38)+1;
            int x = col * 25;
            int y = row * 25;
            int []box={x,y,x+50,y+50};
            for(Iterator<Wall> iterator = walls.iterator(); iterator.hasNext();)//此处后面可加入检测已添加的功能方块
            {
                Wall wall=iterator.next();
                int []wallBox=wall.getCollisionBox();
                if(box[0] < wallBox[2] &&
                        box[2] > wallBox[0] &&
                        box[1] < wallBox[3] &&
                        box[3] > wallBox[1])
                {
                    continue;//如果碰撞了就重新生成
                }else
                {
                    functionBox functionBox=new functionBox(x,y,"SpeedUp");
                    return functionBox;//返回一个可以使用的盒子
                }
            }
        }
        return null;
    }

    public void startFunctionBoxes() {
        startTimer=new Timer();
        startTimer.schedule(new TimerTask(){
            @Override
            public void run()
            {
                functionBox availableBox = getUsablePlace();
                functionBoxes.add(availableBox);
            }
        },2000,11000);
    }

    public void updateFunctionBoxes()//删除功能方块
    {
        List<functionBox> boxesToRemove=new ArrayList<>();
        for(Iterator<functionBox> boxIterator=functionBoxes.iterator();boxIterator.hasNext();)
        {
            functionBox box=boxIterator.next();
            if(box!=null&&!box.isLive)
            {
                boxesToRemove.add(box);
            }
        }
        functionBoxes.removeAll(boxesToRemove);
    }
    public void updateGameState(double deltaTime) {
        hitEnemyTank();
        hitHero();
        hitWall();
        updateFunctionBoxes();
        touchFunctionBoxes();
        if(boss!=null&&boss.isLive) {
            hitBoss();
        }
//        for(int i=0;i<enemytanks.size();i++)
//        {
//            EnemyTank enemyTank=enemytanks.get(i);
//            enemyTank.updataDeltaTime(deltaTime);
//        }
        hero.updataDeltaTime(deltaTime);
        this.handleMovement(deltaTime);
    }

    @Override
    public void run() {

        long lastTime = System.nanoTime();
        final double nsPerUpdate = 1000000000.0 / 60.0; // 目标60帧/秒
        double delta = 0;

        try{
            while (hero.isLive && this.isRunning()) // 游戏运行时循环
            {
                long now = System.nanoTime();
                delta += (now - lastTime) / nsPerUpdate;
                lastTime = now;
                while (delta >= 1) {
                    this.updateGameState(1.0 / 60.0); // 更新游戏状态
                    delta--;
                }
                this.repaint();
                long sleepTime = (long) ((1.0 / 60.0 - (System.nanoTime() - now) / 1000000000.0) * 1000);
                if (sleepTime > 0) {
                    try {
                        Thread.sleep(sleepTime);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }finally
        {
            startTimer.cancel();
            functionBoxes.clear();
            if(hero.timer!=null)
            {
                hero.timer.cancel();
            }
        }

    }
}
