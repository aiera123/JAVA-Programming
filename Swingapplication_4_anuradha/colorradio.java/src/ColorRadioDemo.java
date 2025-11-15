import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorRadioDemo extends JFrame implements ItemListener {
    JRadioButton rRed, rGreen, rBlue;
    ButtonGroup bg;
    JPanel panel;

    ColorRadioDemo() {
    
        setTitle("Color Changer");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

   
        panel = new JPanel();
        panel.setLayout(new FlowLayout());

    
        rRed = new JRadioButton("Red");
        rGreen = new JRadioButton("Green");
        rBlue = new JRadioButton("Blue");

      
        bg = new ButtonGroup();
        bg.add(rRed);
        bg.add(rGreen);
        bg.add(rBlue);

     
        rRed.addItemListener(this);
        rGreen.addItemListener(this);
        rBlue.addItemListener(this);

        panel.add(rRed);
        panel.add(rGreen);
        panel.add(rBlue);

   
        add(panel);

        setVisible(true);
    }

 
    public void itemStateChanged(ItemEvent e) {
        if (rRed.isSelected()) {
            panel.setBackground(Color.RED);
        } else if (rGreen.isSelected()) {
            panel.setBackground(Color.GREEN);
        } else if (rBlue.isSelected()) {
            panel.setBackground(Color.BLUE);
        }
    }

    public static void main(String[] args) {
        new ColorRadioDemo();
    }
}

