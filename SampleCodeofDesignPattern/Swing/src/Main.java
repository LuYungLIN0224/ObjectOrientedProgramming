import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame {
    Main(){
        JButton b=new JButton("hello");
        b.setBounds(130,100,100,40);
        add(b);
        setSize(400,500);
        setLayout(null);
        setVisible(true);
        b.addActionListener(new ActionListener() {
            @Override

            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null,"OH!I am click.");
                setVisible(false);

            }

        });
    }
    public static void main(String[] args) {
        /*JFrame frame=new JFrame();
        JButton b=new JButton("hello");
        b.setBounds(130,100,100,40);
        frame.add(b);
        frame.setSize(400,500);
        frame.setLayout(null);
        frame.setVisible(true);*/
        //System.out.println("Hello world!");
        new Main();
    }
}