import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.List;


import javax.swing.JPanel;


public class BallJpanel extends JPanel implements MouseMotionListener,
        MouseListener {


    // 定義擋板的座標
    static int dx = 200, dy = 550;
    //成績
    static int score = 0;
    //球速
    static int n=10;
    //生命值
    static int hp=n;
    //遊戲速度
    int speed = 5;
    //開始狀態
    static final int START = 0;
    //運行狀態
    static final int RUNNING = 1;
    //暫停狀態
    static final int PASS = 2;
    //結束狀態
    static final int OVER=3;
    //當前的運動狀態
    int state = START;
    //創建List集合存儲Ball類
    List<Ball> list = new ArrayList<Ball>();
    public BallJpanel() {
        // 添加小球類
        for(int i=0;i<hp;i++){
            Ball ball = new Ball();
            list.add(ball);
        }
        move();
        addMouseMotionListener(this);
        addMouseListener(this);
    }


    public void paint(Graphics g) {
        super.paint(g);
        //設置背景顏色
        setBackground(Color.black);
        //畫出擋板
        g.setColor(Color.orange);
        g.fillRect(dx, dy, 100, 20);
        // 畫出小球
        for(int i=0;i<list.size();i++){
            Ball ball = list.get(i);
            g.setColor(Color.white);
            g.fillOval(ball.getX(), ball.getY(), 2 * ball.getR(), 2 * ball.getR());

        }
        //在屏幕上顯示成績與生命值
        g.drawString("成績：" + score, 20, 20);
        g.drawString("生命值："+hp, 20, 40);
        //開始時重置成績、生命值與速度,屏幕上顯示遊戲開始
        if(state==START){
            score=0;
            hp=n;
            speed=5;
            g.setColor(Color.red);
            g.setFont(new Font("微軟雅黑",Font.PLAIN,40));
            g.drawString("遊戲開始",300,250);
        }
        //暫停時屏幕上顯示遊戲暫停
        if(state==PASS){
            g.setColor(Color.red);
            g.setFont(new Font("微軟雅黑",Font.PLAIN,40));
            g.drawString("遊戲暫停",300,250);
        }
        //生命值爲0時遊戲結束,屏幕上顯示遊戲結束
        if(hp==0){
            state=OVER;
            g.setColor(Color.red);
            g.setFont(new Font("微軟雅黑",Font.PLAIN,40));
            g.drawString("遊戲結束",300,250);
        }
        //根據成績調整速度
        if (score >= 40) {
            speed = 4;
        }
        if (score >= 60) {
            speed = 3;
        }
        if (score >= 80) {
            speed = 2;
        }
        if (score >= 100) {
            speed = 1;
        }
    }


    public void move() {
        new Thread() {
            public void run() {
                while (true) {
                    //當運行時
                    if (state == RUNNING) {
                        for(int i=0;i<list.size();i++){
                            Ball ball = list.get(i);
                            // 調用ballMove方法讓小球動起來
                            ball.ballMove();
                            ball.ballBorder();
                            // 小球碰撞
                            for(int j=i+1;j<list.size();j++){
                                Ball ball2 = list.get(j);
                                ball.ballCrash(ball2);
                            }
                        }
                    } else if (state == START) {
                        //開始時將擋板移到屏幕中間
                        dx = 350;
                    } else {
                        //暫停
                    }
                    // 重繪
                    repaint();
                    try {
                        Thread.sleep(speed);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }.start();
    }


    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub


    }


    @Override
    public void mouseMoved(MouseEvent e) {
        // TODO Auto-generated method stub
        //當運行時擋板跟着鼠標移動
        if (state == RUNNING) {
            dx = e.getX() - 100 / 2;
            if (dx <= 0) {
                dx = 0;
            }
            if (dx >= 800 - 116) {
                dx = 684;
            }
            repaint();
        }
    }


    @Override
    public void mouseClicked(MouseEvent e) {
        // TODO Auto-generated method stub
        //開始時單擊鼠標運行 運行時單擊鼠標暫停 暫停時單擊鼠標運行
        if (state == START) {
            state = RUNNING;
        } else if (state == RUNNING) {
            state = PASS;
        } else if(state==PASS){
            state = RUNNING;
        }else if(state==OVER){
            state=START;
            //重置小球的座標
            for(int i=0;i<list.size();i++){
                Ball ball = list.get(i);
                ball.reset();
            }
        }
    }


    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub


    }


    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub


    }


    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub
        //鼠標進入窗口暫停變運行
        if (state == PASS) {
            state = RUNNING;
        }
    }


    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub
        //鼠標離開窗口運行變暫停
        if (state == RUNNING) {
            state = PASS;
        }
    }
}