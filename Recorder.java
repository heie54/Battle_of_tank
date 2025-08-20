package MyGame19;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@SuppressWarnings({"all"})
public class Recorder {
    public static int times=0;
    private static int deadEnemyTankNum = 0; // 死亡坦克数量
    private static BufferedWriter bw = null; // 缓冲写入器
    private static BufferedReader br = null;
    public String recordFile="record.txt"; // 记录文件路径
    private static Boss boss=null;
    private static List<EnemyTank> enemyTanks=new ArrayList<>();
    private static List<Node> nodes = new ArrayList<>();

    public static void setEnemyTanks(List<EnemyTank> enemyTanks)
    {
        Recorder.enemyTanks=enemyTanks;
    }
    public static void clearEnemyTanks()
    {
        enemyTanks.clear();
    }
    public static void setBoss(Boss boss){Recorder.boss=boss;}
    public static void clearFile(String filePath) //清空记录文件
    {
        try
        {
            bw=new BufferedWriter(new FileWriter(filePath));
            bw.write("0\r\n");

        }catch (IOException e)
        {
            e.printStackTrace();
        }finally
        {
            try{
                bw.close();
            }catch (IOException j)
            {
                j.printStackTrace();
            }
        }
    }



    public static List<Node> getNodes(String filePath) {//读取上一盘游戏的数据
        try
        {
            br=new BufferedReader(new FileReader(filePath));
            deadEnemyTankNum= Integer.parseInt(br.readLine());//读取上一盘击败数，只有在选择继续上一把的时候才会调用
            String line="";
            while((line=br.readLine())!=null)
            {
                String[] sp = line.split("\\s+");
                if("B".equals(sp[2])||"H".equals(sp[2])||"Boss".equals(sp[2])){//表明最后一项不是整形
                    Node node=new Node(Integer.parseInt(sp[0]), Integer.parseInt(sp[1]), sp[2]);
                    nodes.add(node);
                }else
                {
                    Node node = new Node(Integer.parseInt(sp[0]), Integer.parseInt(sp[1]), Integer.parseInt(sp[2]));
                    nodes.add(node);
                }
            }
        }catch(IOException e)
        {
            e.printStackTrace();
        }finally {
            try {
                if(br!=null)
                {
                    br.close();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return nodes;
    }



    public static int getDeadEnemyTankNum()
    {
        return deadEnemyTankNum;
    }

    public static void add()
    {
        deadEnemyTankNum++;
    }
    public static void setDeadEnemyTankNum(int num)
    {
        deadEnemyTankNum = num;
    }

    public static void keepMap(Set<Cell> currentWalls, String filePath)
    {
        try
        {
            bw = new BufferedWriter(new FileWriter(filePath));
            bw.write(0 + "\r\n");
            for(Cell cell:currentWalls)
            {
                if(cell.color== Color.RED)
                {
                    bw.write(cell.x* Wall.width + " " + cell.y* Wall.width + " " + "B"+"\r\n");
                }
                if(cell.color==Color.BLUE)//敌方坦克
                {
                    bw.write(cell.x* Wall.width + " " + cell.y* Wall.width + " " + "0"+"\r\n");
                }
                if(cell.color==Color.GREEN)
                {
                    bw.write(cell.x* Wall.width + " " + cell.y* Wall.width + " " + "H"+"\r\n");
                }
                if(cell.color.equals(new Color(128,0,128)))
                {
                    bw.write(cell.x* Wall.width + " " + cell.y* Wall.width + " " + "Boss"+"\r\n");
                }
            }
        }catch (IOException e)
        {
            e.printStackTrace();
        }finally
        {
            if (bw != null) {
                try {
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
    public static void keepRecord(Hero hero, Boss boss, List<EnemyTank> currentEnemyTanks, List<Wall> currentWalls, String savePath)
    {
        try {
            bw = new BufferedWriter(new FileWriter(savePath));
            bw.write(deadEnemyTankNum + "\r\n");
            for (EnemyTank enemyTank : currentEnemyTanks) {
                if (enemyTank.isLive) {
                    bw.write(enemyTank.getX() + " " + enemyTank.getY() + " " + enemyTank.getDirection() + "\r\n");
                }
            }
            for(Wall wall : currentWalls) {
                bw.write(wall.lx + " " + wall.ly + " " + wall.state + "\r\n");
            }
            bw.write(hero.x + " " + hero.y + " " + "H" + "\r\n");
            if(boss!=null&&boss.isLive){
                bw.write(boss.x + " " + boss.y + " " + "Boss" + "\r\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            if (bw != null) {
                try {
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        for(EnemyTank enemyTank : currentEnemyTanks)
        {
            if(enemyTank.isLive)
            {
                enemyTank.isLive=false;
            }
        }
        if(boss!=null&&boss.isLive)
        {
            boss.isLive=false;
        }
    }

}
