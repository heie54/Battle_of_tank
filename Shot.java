package MyGame19;

public class Shot implements Runnable {
    int x;
    int y;
    int direction;
    int speed = 500;
    boolean isLive = true;
    int width=5;
    private long lastUpdateTime = System.nanoTime(); // 动态时间戳


    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int[] getCollisionBox() {
        return new int[]{x, y, x + width, y + width};
    }

    public Shot(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }

    public boolean equals(Shot shot) {
        if(this.x==shot.x&&this.y==shot.y)
        {
            return true;
        }else
            return false;
    }

    public int hashCode() {
        return x+y;
    }
    @Override
    public void run() {//线程每启动一次，就运行这个方法一次，并不是一直运行
        while(true)
        {

            long currentTime = System.nanoTime();
            double deltaTime = (currentTime - lastUpdateTime) / 1e9; // 动态计算时间差
            lastUpdateTime = currentTime;

            try//控制子弹的刷新时间,不然子弹瞬间跑完
            {
                Thread.sleep(2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            switch(direction)
            {
                case 0://向上
                    y -= (int)(speed*deltaTime);
                    break;
                case 1://向右
                    x += (int)(speed*deltaTime);
                    break;
                case 2://向下
                    y += (int)(speed*deltaTime);
                    break;
                case 3://向左
                    x -= (int)(speed*deltaTime);
                    break;
                default:
                    System.out.println("没有方向");
                    break;
            }

            if(!(x>0&&x<1000&&y>0&&y<750&&isLive))
            {
                isLive=false;
                break;//break才是真正的退出循环，也可以从效果上当作是退出了线程
            }
        }
    }
}
