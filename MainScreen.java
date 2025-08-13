import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainScreen {
    private JButton ADMIN;
    private JButton CUSTOMER;
    private JPanel auctionPanel;
    JFrame auctionF = new JFrame();

    public static void main(String[] args) {
        JFrame frame = new JFrame("MainScreen");
        frame.setContentPane(new MainScreen().auctionPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }

    public MainScreen() {

        auctionF.setContentPane(auctionPanel);
        auctionF.pack();
        auctionF.setVisible(true);
        CUSTOMER.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
              new Customer();
            }
        });
        ADMIN.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               new Admin();
            }
        });
    }


}
