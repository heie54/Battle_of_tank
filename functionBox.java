package MyGame19;

public class functionBox {
    int x;
    int y;
    String state=null;
    boolean isLive=true;
    int width=50;

    public functionBox(int x,int y, String state) {
        this.x = x;
        this.y = y;
        this.state = state;
    }

    public int[] getCollisionBox() {
        return new int[]{x, y, x + width, y + width};
    }

}
