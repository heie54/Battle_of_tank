package MyGame19;

public class Node {
    private int x;
    private int y;
    private String state=null; // 0, 1, 2, 3
    private int direction;
    public  Node(int x, int y, String state) {//state储存不同,不储存方向
        this.x = x;
        this.y = y;
        this.state = state;
    }
    public Node(int x,int y,int direction)
    {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getDirection() {
        return this.direction;
    }
    public String getState()
    {
        return state;
    }
    public void setX(int x) {
        this.x = x;
    }
    public void setY(int y) {
        this.y = y;
    }
    public void setDirection(int direction) {
        this.direction = direction;
    }
}
