import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToolbarDemo extends JFrame implements ActionListener {
    JButton btnNew, btnLogin, btnLogout;

    ToolbarDemo() {
       
        setTitle("Toolbar Example");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

  
        JToolBar toolBar = new JToolBar();

       
        btnNew = new JButton("New");
        btnLogin = new JButton("Login");
        btnLogout = new JButton("Logout");

        
        btnNew.addActionListener(this);
        btnLogin.addActionListener(this);
        btnLogout.addActionListener(this);

       
        toolBar.add(btnNew);
        toolBar.add(btnLogin);
        toolBar.add(btnLogout);

        
        add(toolBar, BorderLayout.NORTH);

      
        JTextArea area = new JTextArea();
        add(new JScrollPane(area), BorderLayout.CENTER);

        setVisible(true);
    }

    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnNew) {
            JOptionPane.showMessageDialog(this, "New File Created");
        } else if (e.getSource() == btnLogin) {
            JOptionPane.showMessageDialog(this, "Login Successful");
        } else if (e.getSource() == btnLogout) {
            JOptionPane.showMessageDialog(this, "Logged Out");
        }
    }

    public static void main(String[] args) {
        new ToolbarDemo();
    }
}

