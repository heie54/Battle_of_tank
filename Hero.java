package MyGame19;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Hero extends Tanker {
    Shot shot=null;
//    int velocity=200;//坦克移动速度
    boolean isLive=true;//英雄坦克是否存活
    public Hero(int x, int y,int direction) {
        super(x, y, direction);
    }
    List<Shot> shots=new ArrayList<>();//存放子弹的集合
    List<Wall> walls=new ArrayList<>();//墙壁集合
//    public void setVelocity(int velocity) {
//        this.velocity = velocity;
//    }


    public void setWalls(List<Wall> walls) {
        this.walls = walls;
    }
    public void reset()
    {
        this.setX(100);
        this.setY(100);
        this.setDirection(0);
        this.isLive = true;
        shots.clear();
    }
    public void reset(int x,int y)
    {
        this.setX(x);
        this.setY(y);
        this.setDirection(0);
        this.isLive = true;
        shots.clear();
    }
    public void shotEnemy()
    {

        if(shots.size()==5)
        {
            return;
        }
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
            default:
                System.out.println("没有方向");
                break;
        }

        shots.add(shot);
        // 启动线程并开始修改shot的坐标
        if(shot != null)
        {
            new Thread(shot).start();
        }
    }

    public Wall HitWall(int direction)
    {
        int step=(int)(velocity * deltaTime);
        int []heroBox=this.getCollisionBox();
        switch (direction)
        {
            case 0: // 向上移动
                heroBox[1] -= step;
                break;
            case 1: // 向右移动
                heroBox[0] += step;
                break;
            case 2: // 向下移动
                heroBox[1] += step;
                break;
            case 3: // 向左移动
                heroBox[0] -= step;
                break;
        }
        heroBox=calculateTestBox(direction,heroBox[0],heroBox[1]);

        for(Iterator<Wall> wallIterator = walls.iterator(); wallIterator.hasNext();)
        {
            Wall wall= wallIterator.next();
            int[] wallBox = wall.getCollisionBox();
            if (heroBox[0] < wallBox[2] &&
                    heroBox[2] > wallBox[0] &&
                    heroBox[1] < wallBox[3] &&
                    heroBox[3] > wallBox[1]) {
                return wall; // 返回碰撞的墙壁
            }
        }
        return null;
    }
    public void moveUp()
    {
        Wall wall = HitWall(0);
        int newY=0;
        newY = y - (int)(velocity * deltaTime);
        if(wall != null) {

            //向上撞墙
            if(y>wall.getCollisionBox()[1]){
                newY = wall.getCollisionBox()[3]; // 假设墙壁的下边界是碰撞盒的下边界
            }else if(y<wall.getCollisionBox()[1])
            {
                newY = wall.getCollisionBox()[1]-60; // 假设墙壁的上边界是碰撞盒的上边界
            }
        }
        y = Math.max(0, newY); // 不能超出上边界
    }
    public void moveDown()
    {
        Wall wall = HitWall(2);
        int newY = 0;
        newY = y + (int)(velocity * deltaTime);
        if(wall != null) {
            if(y<wall.getCollisionBox()[1]) {
                newY = wall.getCollisionBox()[1] - 60;
            } else if (y>wall.getCollisionBox()[1])
            {
                newY = wall.getCollisionBox()[3];
            }
        }
        // 边界检测：坦克高度为60（根据drawTank方法中向下方向的绘制高度）
        y = Math.min(750 - 60, newY); // 假设窗口高度为750
    }
    public void moveLeft()
    {
        Wall wall = HitWall(3);
        int newX = 0;
        newX = x - (int)(velocity * deltaTime);
        if(wall != null) {
            if(x>wall.getCollisionBox()[0]){
                newX = wall.getCollisionBox()[2];
            } else if(x<wall.getCollisionBox()[0])//右边界撞墙
            {
                newX = wall.getCollisionBox()[0] - 60;
            }
        }
        x = Math.max(0, newX); // 左边界0
    }
    public void moveRight()
    {
        Wall wall = HitWall(1);
        int newX = 0;
        newX = x + (int)(velocity * deltaTime);
        if(wall != null) {
            if(x>wall.getCollisionBox()[0]){//左边界撞墙
                newX = wall.getCollisionBox()[2];
            } else if(x<wall.getCollisionBox()[0])
            {
                newX = wall.getCollisionBox()[0] - 60;
            }
        }
        x = Math.min(1000 - 60, newX); // 坦克宽度40，右边界1000
    }

}
