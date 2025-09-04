import javax.swing.JFrame;

public class BallJframe {
    // 創建一個窗體對象
    JFrame frame = new JFrame();

    // 自定義方法爲窗體設置屬性
    public void init() {
        // 設置標題
        frame.setTitle("打彈珠");
        // 設置窗體大小、位置
        frame.setBounds(200, 100, 800, 600);
        // 設置默認關閉方式
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 創建畫布對象
        BallJpanel jp = new BallJpanel();
        // 將畫布類對象添加到窗體中
        frame.add(jp);
        // 設置窗口可見
        frame.setVisible(true);

    }

    public static void main(String[] args) {
        BallJframe bf = new BallJframe();
        bf.init();
    }
}