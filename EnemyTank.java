package MyGame19;

import java.util.*;

public class EnemyTank extends Tanker implements Runnable{
    List<Shot> shots=new ArrayList<>();
    int perceptionLength=300; // 感知长度
    int targetShotLength=300; // 狙击探索长度
    List<EnemyTank> enemyTanks=new ArrayList<>();
    List<Wall> walls=new ArrayList<>();//墙壁集合
    Hero hero=null;
    Boss boss=null;
    Map<Integer,Integer> directionMap=new TreeMap<>();
//    double deltaTime;
    boolean isLive=true;//敌人坦克是否存活
    boolean difficultMode=false; // 是否是困难模式
    boolean avoiding=false;
    int formerDirection=0;
    int avoidstep=8;

    public EnemyTank(int x, int y, int direction) {
        super(x, y, direction);
        formerDirection=this.getDirection();
    }
    public void setDifficultMode(boolean is)
    {
        this.difficultMode = is;
    }
    public void setHero(Hero hero)
    {
        this.hero = hero;
    }
    public void setEnemyTanks(List<EnemyTank> enemyTanks) {
        this.enemyTanks = enemyTanks;
    }
    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }
    public void setPerceptionLength(int perceptionLength) {
        this.perceptionLength = perceptionLength;
    }
    public void setTargetShotLength(int targetShotLength) {
        this.targetShotLength = targetShotLength;
    }
    public void setBoss(Boss boss)
    {
        this.boss=boss;
    }
    // 统一碰撞盒计算

    public synchronized boolean TouchedEnemyTank() {//检测与一般坦克和boss坦克的碰撞
        int[] thisBox = this.getCollisionBox();
        for (Iterator<EnemyTank> enemyTankIterator = enemyTanks.iterator(); enemyTankIterator.hasNext(); ) {
            EnemyTank enemyTank = enemyTankIterator.next();
            if (enemyTank != this && enemyTank.isLive) {
                int[] enemyBox = enemyTank.getCollisionBox();
                if (thisBox[0] < enemyBox[2] &&
                        thisBox[2] > enemyBox[0] &&
                        thisBox[1] < enemyBox[3] &&
                        thisBox[3] > enemyBox[1]) {
                    return true;
                }
            }
            if(boss != null && boss.isLive) {
                int[] bossBox = boss.getCollisionBox();
                if (thisBox[0] < bossBox[2] &&
                        thisBox[2] > bossBox[0] &&
                        thisBox[1] < bossBox[3] &&
                        thisBox[3] > bossBox[1]) {
                    return true;
                }
            }

        }
        return false;
    }

    public synchronized boolean TouchedEnemyTank(int [] box) {//
        for (Iterator<EnemyTank> enemyTankIterator = enemyTanks.iterator(); enemyTankIterator.hasNext(); ) {
            EnemyTank enemyTank = enemyTankIterator.next();
            if (enemyTank != this && enemyTank.isLive) {
                int[] enemyBox = enemyTank.getCollisionBox();
                if (box[0] < enemyBox[2] &&
                        box[2] > enemyBox[0] &&
                        box[1] < enemyBox[3] &&
                        box[3] > enemyBox[1]) {
                    return true;
                }
            }
            if(boss != null && boss.isLive) {
                int[] bossBox = boss.getCollisionBox();
                if (box[0] < bossBox[2] &&
                        box[2] > bossBox[0] &&
                        box[1] < bossBox[3] &&
                        box[3] > bossBox[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hitBoundary() {//边界和墙壁
        int []box=this.getCollisionBox();
        boolean flag=false;
        flag=box[0] <= 0 || box[1] <= 0 || box[2] >= 1000 || box[3] >= 750;

        if(flag){
            return flag;
        }else {
            for(Wall wall:walls)
            {
                int[] wallBox = wall.getCollisionBox();
                if (box[0] < wallBox[2] &&
                        box[2] > wallBox[0] &&
                        box[1] < wallBox[3] &&
                        box[3] > wallBox[1]) {
                    flag = true;
                    break; // 立即退出循环
                }
            }
        }
        return flag;
    }
    public boolean hitBoundary(int [] box) {
        boolean flag=false;
        flag= box[0] <= 0 || box[1] <= 0 || box[2] >= 1000 || box[3] >= 750;
        if(flag){
            return flag;
        }else {
            if(walls!=null){
                for (Iterator<Wall> wallIterator = walls.iterator(); wallIterator.hasNext(); ) {
                    Wall wall = wallIterator.next();
                    if(wall!=null){
                        int[] wallBox = wall.getCollisionBox();
                        if (box[0] < wallBox[2] &&
                                box[2] > wallBox[0] &&
                                box[1] < wallBox[3] &&
                                box[3] > wallBox[1]) {
                            flag = true;
                            break; // 立即退出循环
                        }
                    }
                }
            }
        }
        return flag;
    }

//    public boolean touchedHero()
//    {
//        int []heroBox = hero.getCollisionBox();
//        int[] enemyBox = this.getCollisionBox();
//        if (heroBox[0] < enemyBox[2] &&
//            heroBox[2] > enemyBox[0] &&
//            heroBox[1] < enemyBox[3] &&
//            heroBox[3] > enemyBox[1])
//            return true;
//        return false;
//    }

    public boolean touchedHero(int [] box)
    {
        int []heroBox = hero.getCollisionBox();
        if (heroBox[0] < box[2] &&
                heroBox[2] > box[0] &&
                heroBox[1] < box[3] &&
                heroBox[3] > box[1])
            return true;
        return false;
    }
    public boolean touchedHeroShot(int []box)
    {
        for(Iterator<Shot> shotIterator = hero.shots.iterator(); shotIterator.hasNext();)
        {
            Shot shot=shotIterator.next();
            if (shot.isLive) {
                int[] shotBox = shot.getCollisionBox();
                if (shotBox[0] < box[2] &&
                        shotBox[2] > box[0] &&
                        shotBox[1] < box[3] &&
                        shotBox[3] > box[1])
                    return true;
            }
        }
        return false;
    }
    private boolean wouldCollide(int testDirection) {//判断某一个方向
        // 保存原方向

        // 计算预测碰撞盒
        int testX = getX();
        int testY = getY();
        int step=(int)(getVelocity() * deltaTime); // 假设deltaTime为0.016秒
//        int times=0;//脱离碰撞需要的移动次数
        boolean collide=false;

            switch (testDirection) {
                case 0:
                    testY -= step; // 向上移动
                    break;
                case 1:
                    testX += step; // 向右移动
                    break;
                case 2:
                    testY += step; // 向下移动
                    break;
                case 3:
                    testX -= step; // 向左移动
                    break;
            }
            int[] testBox = calculateTestBox(testDirection, testX, testY);
            collide = hitBoundary(testBox) || TouchedEnemyTank(testBox);
//            times++;

//        System.out.println(" Would Collide: " + collide);
        return collide;
    }
    public int getCorrectDirection()
    {
        SortedMap<Integer ,Integer > directionMap= new TreeMap<>();
        int step=(int)(getVelocity() * deltaTime);
        int testX = getX();
        int testY = getY();
        int upTimes=0, rightTimes=0, downTimes=0, leftTimes=0;//向四个方向触碰所需要的次数

        int uptestY = testY;
        while(true)
        {
            uptestY-=step;
            int []testBox=calculateTestBox(0, testX, uptestY);
            boolean flag= hitBoundary(testBox) || TouchedEnemyTank(testBox);
            if(!flag)
            {
                upTimes++;
            }else {
                directionMap.put(upTimes,0);
                break;
            }
        }

        int righttestX = testX;
        while(true)
        {
            righttestX+=step;
            int []testBox=calculateTestBox(1, righttestX, testY);
            boolean flag= hitBoundary(testBox) || TouchedEnemyTank(testBox);
            if(!flag)
            {
                rightTimes++;
            }else {
                directionMap.put(rightTimes,1);
                break;
            }
        }

        int downtestY = testY;
        while(true)
        {
            downtestY+=step;
            int []testBox=calculateTestBox(2, testX, downtestY);
            boolean flag= hitBoundary(testBox) || TouchedEnemyTank(testBox);
            if(!flag)
            {
                downTimes++;
            }else {
                directionMap.put(downTimes,2);
                break;
            }
        }

        int lefttestX = testX;
        while(true)
        {
            lefttestX-=step;
            int []testBox=calculateTestBox(3, lefttestX, testY);
            boolean flag= hitBoundary(testBox) || TouchedEnemyTank(testBox);
            if(!flag)
            {
                leftTimes++;
            }else {
                directionMap.put(leftTimes,3);
                break;
            }
        }
        List<Integer> keysArray=new ArrayList<>(directionMap.values());
        int correctDirection=keysArray.get(keysArray.size()-1);//获取最大的方向
        if (correctDirection == formerDirection && keysArray.size() >= 2) {
            // 有足够的元素，获取倒数第二个方向
            return keysArray.get(keysArray.size() - 2);
        } else if (correctDirection == formerDirection) {
            // 元素不足，返回随机方向
            int newDir;
            do {
                newDir = (int) (Math.random() * 4);
            } while (newDir == formerDirection);
            return newDir;
        }

        return correctDirection;
    }
    public int CorrectDirection() {
        return getCorrectDirection();
    }
    public void touch_changeDirection()//受到碰撞所以转向
    {
        int newDir=0;
        newDir = CorrectDirection();
        this.setDirection(newDir);
        formerDirection = newDir; // 更新原方向
//        System.out.println("碰撞转向");
        moveToDirection(newDir);
    }

    public void changeDirection() {//正常情况下的转向
        int newDir=0;
        int attempts=0;
        while (attempts < 15) {
            newDir = (int) (Math.random() * 4);
            if (newDir != this.getDirection() ) {
                setDirection(newDir);
                break;
            }
            attempts++;
        }
    }
//射击我方坦克的在直角坐标系内时
    public boolean targetShot(int length)
    {
        int step=(int)(getVelocity() * deltaTime);
        int testX = getX();
        int testY = getY();

        int times=0;
        int uptestY = testY;
        while(times<=length)
        {
            uptestY-=step;
            times++;
            int []testBox=calculateTestBox(0, testX, uptestY);
            boolean flag= touchedHero(testBox);
            if(flag)
            {
                this.setDirection(0);
                Shot shot = new Shot(this.getX() + 15, this.getY(), 0);
                shots.add(shot);
                new Thread(shot).start();
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }

        times=0;
        int righttestX = testX;
        while(times<=length)
        {
            righttestX+=step;
            times++;
            int []testBox=calculateTestBox(1, righttestX, testY);
            boolean flag= touchedHero(testBox);
            if(flag)
            {
                this.setDirection(1);
                Shot shot = new Shot(this.getX() + 60, this.getY() + 15, 1);
                shots.add(shot);
                new Thread(shot).start();
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }

        times=0;
        int downtestY = testY;
        while(times<=length)
        {
            downtestY+=step;
            times++;
            int []testBox=calculateTestBox(2, testX, downtestY);
            boolean flag= touchedHero(testBox);
            if(flag)
            {
                this.setDirection(2);
                Shot shot = new Shot(this.getX() + 15, this.getY() + 60, 2);
                shots.add(shot);
                new Thread(shot).start();
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }

        times=0;
        int lefttestX = testX;
        while(times<=length)
        {
            lefttestX-=step;
            times++;
            int []testBox=calculateTestBox(3, lefttestX, testY);
            boolean flag= touchedHero(testBox);
            if(flag)
            {
                this.setDirection(3);
                Shot shot = new Shot(this.getX(), this.getY() + 15, 3);
                shots.add(shot);
                new Thread(shot).start();
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }
        return false;
    }
    //感知附近的主角子弹，并做出反应
    public boolean perception(int length)
    {
        int step=(int)(getVelocity() * deltaTime);
        int testX = getX();
        int testY = getY();

        int uptestY = testY;
        int times=0;
        while(times<=length)
        {
            uptestY-=step;
            times++;
            int []testBox=calculateTestBox(0, testX, uptestY);
            boolean flag= touchedHeroShot(testBox);
            if(flag)
            {
                int direction=0;
                while(direction==0||direction==2)
                {
                    direction=(int)(Math.random()*4);
                }
                this.setDirection(direction);
                avoiding = true;
                avoidstep=8;
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }

        times=0;
        int righttestX = testX;
        while(times<=length)
        {
            righttestX+=step;
            times++;
            int []testBox=calculateTestBox(1, righttestX, testY);
            boolean flag= touchedHeroShot(testBox);
            if(flag)
            {
                int direction=1;
                while(direction==1||direction==3)
                {
                    direction=(int)(Math.random()*4);
                }
                this.setDirection(direction);
                avoiding = true;
                avoidstep=8;
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }


        times=0;
        int downtestY = testY;
        while(times<=length)
        {
            downtestY+=step;
            times++;
            int []testBox=calculateTestBox(2, testX, downtestY);
            boolean flag= touchedHeroShot(testBox);
            if(flag)
            {
                int direction=2;
                while(direction==2||direction==0)
                {
                    direction=(int)(Math.random()*4);
                }
                this.setDirection(direction);
                avoiding = true;
                avoidstep=8;
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }

        times=0;
        int lefttestX = testX;
        while(times<=length)
        {
            lefttestX-=step;
            times++;
            int []testBox=calculateTestBox(3, lefttestX, testY);
            boolean flag= touchedHeroShot(testBox);
            if(flag)
            {
                int direction=3;
                while(direction==3||direction==1)
                {
                    direction=(int)(Math.random()*4);
                }
                this.setDirection(direction);
                avoiding = true;
                avoidstep=8;
                return true;
            }else if(hitBoundary(testBox))
            {
                break;
            }
        }
        return false;
    }
    public void moveToDirection(int direction)
    {
        switch (direction) {
            case 0: moveUp(); break;
            case 1: moveRight(); break;
            case 2: moveDown(); break;
            case 3: moveLeft(); break;
        }
    }
    @Override
    public void run()
    {
        while(true){
            if(isLive&&shots.size()<2)
            {
                Shot shot=null;
                switch (this.getDirection())
                {
                    case 0:
                        shot = new Shot(this.getX() + 15, this.getY(), 0);
                        break;
                    case 1:
                        shot = new Shot(this.getX() + 60, this.getY() + 15, 1);
                        break;
                    case 2:
                        shot = new Shot(this.getX() + 15, this.getY() + 60, 2);
                        break;
                    case 3:
                        shot = new Shot(this.getX(), this.getY() + 15, 3);
                        break;
                }
                shots.add(shot);
                new Thread(shot).start();
            }


            if(isLive){
                boolean ischangeDirection = false;
                boolean isTargeted = false; // 是否已经追踪到目标
                int times=0;
                for (int i = 0; i < 40; i++) {
                    //困难模式时启用
                    //追踪地方位置，检测到平面坐标系时追击
                    if(avoiding)
                    {
                        moveToDirection(this.getDirection());
                        avoidstep--;
                        if(avoidstep<=0)
                        {
                            avoiding = false; // 停止躲避
                        }
                        try{
                            Thread.sleep(20);
                        }catch (InterruptedException e)
                        {
                            e.printStackTrace();
                        }
                        if (hitBoundary() || TouchedEnemyTank()) {
                            // 立即终止规避并处理碰撞
                            avoiding = false;
                            touch_changeDirection();
                            ischangeDirection = true;
                        }
                        continue;
                    }
                    if (!isTargeted && hero != null) {
                        if (targetShot(targetShotLength)) {
                            isTargeted = true; // 已经追踪到目标，防止重复连续追踪
                        }
                    }
                    perception(perceptionLength);

                    if (hitBoundary() || TouchedEnemyTank()) {
                        if(times<15){//防二者同向贴近卡死
                            this.touch_changeDirection();//寻找最宽的地方
                            times++;
                            ischangeDirection = true;
                            continue; // 立即退出当前移动循环
                        }else
                        {
                            this.changeDirection(); // 改变方向
                            ischangeDirection = true;
                        }
                    }

                    moveToDirection(this.getDirection());
                    try { Thread.sleep(20); } catch (InterruptedException e) {}
                }
                if(!ischangeDirection) {
                    // 如果没有改变方向，随机改变方向
                        this.changeDirection();
                }
                //控制换方向之后停多长时间
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if(!isLive) {
                for(Shot shot:shots)
                {
                    shot.isLive=false;
                }
                break;
            }
        }
    }
}
