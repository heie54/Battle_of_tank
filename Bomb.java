package MyGame19;

public class Bomb {//属于面板的方法
    int x,y;
    int lifetime=20;
    boolean isLive=true;

    public Bomb(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public void lifeDown()
    {
        if(lifetime>0)
        {
            lifetime--;
        }
        else
        {
            isLive=false;
        }
    }

}
