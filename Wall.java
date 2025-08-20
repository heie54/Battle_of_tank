package MyGame19;

public class Wall {
    int lx;
    int ly;
    static int width=25;
    static int height=25;
    String state=null;

    public Wall(int lx, int ly,String state) {
        this.lx = lx;
        this.ly = ly;
        this.state=state;
    }

    public int[] getCollisionBox() {
        return new int[]{lx, ly, lx + width, ly + height};
    }
    public String getState()
    {
        return state;
    }
}
