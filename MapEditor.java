package MyGame19;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

class Cell {
    int x;
    int y;
    Color color;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean equals(Object e) {
        if (this == e) return true;
        else if(!(e instanceof Cell)) return false;
        return this.x == ((Cell) e).x && this.y == ((Cell) e).y;
    }

    public int hashCode() {
        return Objects.hash(x, y);


    }
}

public class MapEditor extends JPanel{
    Color [][]filled=new Color[30][40];//地图填充颜色
    Set<Cell> hoverCells = new HashSet<>(); // 用于存储悬停的格子
    Set<Cell> currentCells = new HashSet<>(); // 用于存储当前的墙格子
    Color currentColor = Color.RED; // 当前填充颜色
    JButton backButton = null;
    JButton saveButton = null;
    JButton clearButton = null; // 清除按钮
    public Point hoverCell=new Point(-1,-1);
    boolean isDragging = false; // 是否正在拖拽

    public MapEditor(Game game){
        Game.cardPanel.add(this,"editor");
        this.setLayout(null);//绝对布局
//        this.setTitle("网格地图编辑器");
        backButton = new JButton("返回主菜单");
        backButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        backButton.setBackground(new Color(200, 100, 100));
        backButton.setForeground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBounds(1020, 250, 150, 40); // 设置位置和大小
        backButton.addActionListener(e->
        {
            game.backToStartPanelFromOthers();
        });

        this.add(backButton);

        saveButton = new JButton("保存地图");
        saveButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        saveButton.setBackground(new Color(200, 100, 100));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);
        saveButton.setBounds(1020, 200, 150, 40); // 设置位置和大小

        saveButton.addActionListener(e -> {
            // 保存地图逻辑
            Recorder.clearFile("map.txt"); // 清空之前的地图文件
            String filePath = "map.txt"; // 你可以修改为实际的文件路径
            for(int row = 0; row < filled.length; row++) {// y
                for (int col = 0; col < filled[row].length; col++) {// x
                    if (filled[row][col] != null) {
                        Cell cell= new Cell(col, row);
                        cell.setColor(filled[row][col]);
                        currentCells.add(cell);
                    }
                }
            }
            Recorder.keepMap(currentCells, filePath);

        });
        this.add(saveButton);

        clearButton = new JButton("清空地图");
        clearButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        clearButton.setBackground(new Color(200, 100, 100));
        clearButton.setForeground(Color.WHITE);
        clearButton.setFocusPainted(false);
        clearButton.setBounds(1020, 300, 150, 40); // 设置位置和大小

        clearButton.addActionListener(e->{
            for(int row = 0; row < filled.length; row++) {// y
                for (int col = 0; col < filled[row].length; col++) {// x
                    filled[row][col] = null;
                }
            }
            repaint();
        });
        this.add(clearButton);

        ButtonGroup group=new ButtonGroup();
        JRadioButton redButton = new JRadioButton("墙体");
        redButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        redButton.setBackground(Color.WHITE);
        redButton.setForeground(Color.BLACK);
        redButton.setFocusPainted(false);
        redButton.setBounds(10, 10, 150, 30); // 设置位置和大小
        redButton.addActionListener(e->
        {
            currentColor = Color.RED; // 设置当前颜色为红色
        });
        group.add(redButton);

        JRadioButton blueButton=new JRadioButton("敌方坦克");
        blueButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        blueButton.setBackground(Color.WHITE);
        blueButton.setForeground(Color.BLACK);
        blueButton.setFocusPainted(false);
        blueButton.setBounds(10, 50, 150, 30); // 设置位置和大小
        blueButton.addActionListener(e->{
            currentColor = Color.BLUE; // 设置当前颜色为蓝色
        });
        group.add(blueButton);

        JRadioButton greenButton=new JRadioButton("我方坦克");
        greenButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        greenButton.setBackground(Color.WHITE);
        greenButton.setForeground(Color.BLACK);
        greenButton.setFocusPainted(false);
        greenButton.setBounds(10, 90, 150, 30); // 设置位置和大小
        greenButton.addActionListener(e->{
            currentColor = Color.GREEN; // 设置当前颜色为绿色
        });
        group.add(greenButton);

        JRadioButton purpleButton=new JRadioButton("Boss");
        purpleButton.setFont(new Font("微软雅黑", Font.BOLD, 16));
        purpleButton.setBackground(Color.WHITE);
        purpleButton.setForeground(Color.BLACK);
        purpleButton.setFocusPainted(false);
        purpleButton.setBounds(10, 130, 150, 30); // 设置位置和大小
        purpleButton.addActionListener(e->{
            currentColor = new Color(128,0,128); // 设置当前颜色为绿色
        });
        group.add(purpleButton);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(null);
        buttonPanel.setBounds(1020, 400, 200, 200);

        buttonPanel.add(redButton);
        buttonPanel.add(blueButton);
        buttonPanel.add(greenButton);
        buttonPanel.add(purpleButton);
        this.add(buttonPanel);

        this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                    handelCellClick(e);
            }
            @Override
            public void mousePressed(MouseEvent e) {
                isDragging=true;
            }
            public void mouseReleased(MouseEvent e) {
                isDragging=false;
                if(hoverCells!=null){
                    for (Iterator<Cell> cellIterator = hoverCells.iterator(); cellIterator.hasNext(); ) {
                        Cell cell = cellIterator.next();
                        handleCell(cell.y, cell.x);//处理悬停格子
                    }
                    hoverCells.clear();//清空悬停集合
                }
            }
        });

        this.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {//把选中单元格添加，最后在统一改颜色
                if(isDragging) {
                    updateHoverCell(e);
                    hoverCells.add(new Cell(hoverCell.x, hoverCell.y));
                }
            }
            @Override
            public void mouseMoved(MouseEvent e) {//实现选中单元格的可视化
//                System.out.println("moving");
                updateHoverCell(e);
            }
        });
    }


    @Override
    public void paint(Graphics g) {
        super.paint(g);
        g.fillRect(0,0,1000,750);
        this.drawCell(g);//注意此时g已经被改为了白色
        this.drawUI(g);
    }
    public void handleCell(int row,int col)//反转选中单元格的颜色
    {
        if(col>=0 && col<40 && row>=0 && row<30) {
            if (filled[row][col] == null) {
                filled[row][col] = currentColor; // 填充当前颜色
            } else {
                filled[row][col] = null; // 清除填充
            }
            repaint(col*25,row*25,25,25); // 重绘格子
        }
    }
    public void handelCellClick(MouseEvent e)//效果同上，但是跟鼠标点击绑定
    {
        int col=e.getX()/25;//列
        int row=e.getY()/25;//行
        if(col>=0 && col<40 && row>=0 && row<30) {
            if (filled[row][col] == null) {
                filled[row][col] = currentColor; // 填充当前颜色
            } else {
                filled[row][col] = null; // 清除填充
            }
            repaint(col*25,row*25,25,25); // 重绘格子
        }
    }
    public void updateHoverCell(MouseEvent e)//更新选中单元格的状态
    {
        int col = e.getX() / 25;
        int row = e.getY() / 25;

        // 检查位置是否有效且发生变化
        if (row >= 0 && row < 30 && col >= 0 && col < 40) {
            if (hoverCell.x != col || hoverCell.y != row) {
                hoverCell.setLocation(col, row);
                repaint();
            }
        } else if (hoverCell.x != -1 || hoverCell.y != -1) {
            hoverCell.setLocation(-1, -1);
            repaint();
        }
    }
    public void drawUI(Graphics g)
    {
        g.setColor(Color.BLACK);
        g.setFont(new Font("微软雅黑", Font.BOLD, 16));
        g.drawString("网格地图编辑器 (40x30)", 1020, 30);

        // 绘制状态提示
        g.setFont(new Font("微软雅黑", Font.BOLD, 14));
        g.drawString("点击格子填充/取消填充", 1020, 60);
        g.drawString("当前悬停: " + (hoverCell.x != -1 ?
                ("行:" + (hoverCell.y+1) + ", 列:" + (hoverCell.x+1)) : "无"), 1020, 100);
    }
    public void drawCell(Graphics g)//每次repaint都会再绘制所有的格子
    {
        g.setColor(Color.LIGHT_GRAY);
        int cellSize=25;
        int cols=1000/cellSize;//列
        int rows=750/cellSize;//行
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int x=col*25;
                int y=row*25;
                // 绘制格子背景（如果被填充则用红色）
                if (filled[row][col]!=null) {
                    g.setColor(filled[row][col]);
                    g.fillRect(x, y, 25, 25);
                }
//                if(hoverCell.x == col && hoverCell.y == row) {
//                    // 如果鼠标悬停在当前格子上，绘制一个边框
//                    g.setColor(Color.YELLOW);
//                    g.drawRect(x, y, 25, 25);
//                }

                // 绘制格子边框
                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(x, y, 25, 25);

                if (hoverCell.x == col && hoverCell.y == row && filled[row][col]==null) {
                    g.setColor(Color.YELLOW);
                    g.fillRect(x, y, 25, 25);
                }
            }
        }
    }
}
