package MyGame19;


import java.util.Timer;
import java.util.TimerTask;

public class Tanker {
    public int x;
    public int y;
    private int direction;//0,1,2,3
    public int velocity=500;
    boolean isLive = true; // 坦克是否存活
    double deltaTime=0.016; // 默认值为16ms
    int speedBoostCount=0;
    int baseVelocity=0;
    Timer timer=null;
    public Tanker(int x,int y,int direction)
    {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
    public void updataDeltaTime(double deltaTime)
    {
        this.deltaTime = deltaTime;
    }
    public void setVelocity(int velocity) {
        this.velocity = velocity;
    }
    public int getVelocity() {
        return this.velocity;
    }

    public int[] getCollisionBox() {
        int width, height;
        switch (this.getDirection()) {
            case 0: // 上下方向 (40x60)
                width = 40;
                height = 60;
                return new int[]{x, y, x + width, y + height};
            case 1: // 左右方向 (60x40)
                width = 60;
                height = 40;
                return new int[]{x, y, x + width, y + height};
            case 2: // 上下方向 (40x60)
                width = 40;
                height = 60;
                return new int[]{x, y, x + width, y + height};
            case 3: // 左右方向 (60x40)
                width = 60;
                height = 40;
                return new int[]{x, y, x + width, y + height};
            default:
                throw new IllegalArgumentException("Invalid direction");
        }
    }
    public int[] calculateTestBox(int dir, int testX, int testY) {
        int width, height;
        switch (dir) {
            case 0: case 2: width=40; height=60; break;
            case 1: case 3: width=60; height=40; break;
            default: throw new IllegalArgumentException();
        }
        return new int[]{testX, testY, testX + width, testY + height};
    }
    public void speedUp()//加速5s，后续可添加参数作为可自定义时间的加速或者加速幅度
    {
        if (speedBoostCount == 0) {
            baseVelocity = getVelocity(); // 首次加速时保存基础速度
        }
        if(speedBoostCount<6) { // 限制最大加速次数为6次
            speedBoostCount++;
        } // 加速次数+1
        this.setVelocity(baseVelocity + 50 * speedBoostCount); // 叠加速度加成

        // 取消之前的计时器（如果有）
        if (timer != null) {
            timer.cancel();
        }

        // 创建新计时器
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                setVelocity(baseVelocity); // 恢复基础速度
                speedBoostCount=0;
            }
        }, 7000); // 每次加速都重置计时器，7秒后触发复原
    }
    public void speedDown()
    {
        this.setVelocity(this.getVelocity()-50);
        if(this.getVelocity()<50)
            this.setVelocity(50);

    }

    public void moveUp()
    {
        int newY = y - (int)(velocity * deltaTime);
        y = Math.max(0, newY); // 不能超出上边界
    }
    public void moveDown()
    {
        int newY = y + (int)(velocity * deltaTime);
        // 边界检测：坦克高度为60（根据drawTank方法中向下方向的绘制高度）
        y = Math.min(750 - 60, newY); // 假设窗口高度为750
    }
    public void moveLeft()
    {
        int newX = x - (int)(velocity * deltaTime);
        x = Math.max(0, newX); // 左边界0
    }
    public void moveRight()
    {
        int newX = x + (int)(velocity * deltaTime);
        x = Math.min(1000 - 60, newX); // 坦克宽度40，右边界1000
    }
    public void setDirection(int direction) {
        this.direction = direction;
    }
    public int getDirection() {
        return direction;
    }
    public int getX()
    {
        return x;
    }
    public int getY()
    {
        return y;
    }
    public void setX(int x)
    {
        this.x = x;
    }
    public void setY(int y)
    {
        this.y = y;
    }
}
