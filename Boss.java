package MyGame19;

import java.util.Iterator;

public class Boss extends EnemyTank implements Runnable{
    public Boss(int x, int y, int direction) {
        super(x, y, direction);
        difficultMode=true;
        perceptionLength=600; // 感知长度
        targetShotLength=500; // 狙击探索长度
        formerDirection=this.getDirection();
    }



    public int traceTarget()//在没有因为障碍物或敌人坦克而改变方向的情况下，追踪目标坦克
            //                  但是只能在空地追踪，不然可能导致坦克强行往一个方向导致其卡死
    {
        int targetX = hero.getX();
        int targetY = hero.getY();
        int currentX = this.getX();
        int currentY = this.getY();
        int distanceX= Math.abs(targetX - currentX);
        int distanceY = Math.abs(targetY - currentY);
        if(distanceX>distanceY)//距离越远的方向则优先朝其移动
        {
            if(targetX<currentX) {
                return 3; // 向左
            }else
                return 1;
        }else
        {
            if(targetY<currentY)
            {
                return 0; // 向上
            }else
                return 2;
        }
    }
    public void changeTargetDirection()
    {
        this.setDirection(this.traceTarget());
    }
    public synchronized boolean TouchedEnemyTank() {//检测与一般坦克的碰撞
        int[] thisBox = this.getCollisionBox();
        for (Iterator<EnemyTank> enemyTankIterator = enemyTanks.iterator(); enemyTankIterator.hasNext(); ) {
            EnemyTank enemyTank = enemyTankIterator.next();
            int[] enemyBox = enemyTank.getCollisionBox();
            if (thisBox[0] < enemyBox[2] &&
                    thisBox[2] > enemyBox[0] &&
                    thisBox[1] < enemyBox[3] &&
                    thisBox[3] > enemyBox[1]) {
                return true;
            }
        }
        return false;
    }
    public void returnToOriginalVelocity()
    {
        this.setVelocity(300); // 恢复正常速度
    }
    public void regulateVelocity()//根据距离调控速度
    {
        if (hero != null) {
            int heroX = hero.getX();
            int heroY = hero.getY();
            int bossX = this.getX();
            int bossY = this.getY();
            int distanceX = Math.abs(heroX - bossX);
            int distanceY = Math.abs(heroY - bossY);
            if (distanceX > 800 || distanceY > 600) {
                this.setVelocity(430);
            } else if(distanceX> 600 || distanceY > 400) {
                this.setVelocity(350); // 恢复正常速度
            }else
            {
                returnToOriginalVelocity();
            }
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
                    if(difficultMode&&avoiding)
                    {
                        this.setVelocity(380);//规避时加速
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
                            returnToOriginalVelocity();
                            touch_changeDirection();
                            ischangeDirection = true;
                        }
                        continue;
                    }else
                    {
                        returnToOriginalVelocity();
                    }
                    if(difficultMode){
                        if (!isTargeted && hero != null) {
                            if (targetShot(targetShotLength)) {
                                isTargeted = true; // 已经追踪到目标，防止重复连续追踪
                            }
                        }
                    }
                    if(difficultMode)//实时检测周围的子弹
                    {
                        perception(perceptionLength);
                    }

                    if (hitBoundary() || TouchedEnemyTank()) {
                        if(times<15){//防二者同向贴近卡死
                            this.touch_changeDirection();//寻找最宽的地方
                            times++;
                            ischangeDirection = true;
                            continue; // 立即退出当前移动循环
                        }
//                        else
//                        {
//                            this.changeTargetDirection(); // 改变方向
//                            ischangeDirection = true;
//                        }
                    }
                    regulateVelocity();
                    moveToDirection(this.getDirection());
                    try { Thread.sleep(20); } catch (InterruptedException e) {}
                }
                if(!ischangeDirection) {
                    // 如果没有改变方向，随机改变方向
                    this.changeTargetDirection();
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
